package com.btkeyboard;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHidDevice;
import android.bluetooth.BluetoothHidDeviceAppSdpSettings;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.util.concurrent.Executor;

@SuppressLint("MissingPermission")
public class BluetoothHidService {

    private static final String TAG = "BluetoothHidService";

    public interface Callback {
        void onRegistered();
        void onUnregistered();
        void onDeviceConnected(BluetoothDevice device);
        void onDeviceDisconnected(BluetoothDevice device);
        void onError(String message);
    }

    private final Context context;
    private final BluetoothAdapter btAdapter;
    private final Callback callback;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private BluetoothHidDevice hidDevice;
    private BluetoothDevice connectedDevice;
    private boolean registered = false;

    // SDP settings — describes us as a keyboard to the host
    private static final BluetoothHidDeviceAppSdpSettings SDP_SETTINGS =
        new BluetoothHidDeviceAppSdpSettings(
            "BT Keyboard",
            "Bluetooth Keyboard App",
            "Claude",
            BluetoothHidDevice.SUBCLASS1_KEYBOARD,
            HidConstants.KEYBOARD_REPORT_DESCRIPTOR
        );

    private final BluetoothHidDevice.Callback hidCallback = new BluetoothHidDevice.Callback() {
        @Override
        public void onAppStatusChanged(BluetoothDevice pluggedDevice, boolean registered) {
            mainHandler.post(() -> {
                BluetoothHidService.this.registered = registered;
                if (registered) {
                    Log.d(TAG, "HID app registered");
                    callback.onRegistered();
                } else {
                    Log.d(TAG, "HID app unregistered");
                    callback.onUnregistered();
                }
            });
        }

        @Override
        public void onConnectionStateChanged(BluetoothDevice device, int state) {
            mainHandler.post(() -> {
                if (state == BluetoothProfile.STATE_CONNECTED) {
                    connectedDevice = device;
                    Log.d(TAG, "Device connected: " + device.getName());
                    callback.onDeviceConnected(device);
                } else if (state == BluetoothProfile.STATE_DISCONNECTED) {
                    connectedDevice = null;
                    Log.d(TAG, "Device disconnected");
                    callback.onDeviceDisconnected(device);
                }
            });
        }

        @Override
        public void onGetReport(BluetoothDevice device, byte type, byte id, int bufferSize) {
            // Respond with an empty report
            if (hidDevice != null) {
                hidDevice.replyReport(device, type, id, new byte[8]);
            }
        }

        @Override
        public void onSetReport(BluetoothDevice device, byte type, byte id, byte[] data) {
            // LED state changes from host (NumLock, CapsLock, etc.) — ignore for now
        }

        @Override
        public void onInterruptData(BluetoothDevice device, byte reportId, byte[] data) {}

        @Override
        public void onSetProtocol(BluetoothDevice device, byte protocol) {}

        @Override
        public void onVirtualCableUnplug(BluetoothDevice device) {
            mainHandler.post(() -> {
                connectedDevice = null;
                callback.onDeviceDisconnected(device);
            });
        }
    };

    private final BluetoothProfile.ServiceListener profileListener = new BluetoothProfile.ServiceListener() {
        @Override
        public void onServiceConnected(int profile, BluetoothProfile proxy) {
            if (profile == BluetoothProfile.HID_DEVICE) {
                hidDevice = (BluetoothHidDevice) proxy;
                Log.d(TAG, "HID profile connected, registering app...");
                Executor executor = command -> mainHandler.post(command);
                boolean ok = hidDevice.registerApp(SDP_SETTINGS, null, null, executor, hidCallback);
                if (!ok) {
                    callback.onError("Failed to register HID app");
                }
            }
        }

        @Override
        public void onServiceDisconnected(int profile) {
            if (profile == BluetoothProfile.HID_DEVICE) {
                hidDevice = null;
                registered = false;
                Log.d(TAG, "HID profile disconnected");
            }
        }
    };

    public BluetoothHidService(Context context, BluetoothAdapter adapter, Callback callback) {
        this.context = context;
        this.btAdapter = adapter;
        this.callback = callback;
    }

    public void start() {
        boolean ok = btAdapter.getProfileProxy(context, profileListener, BluetoothProfile.HID_DEVICE);
        if (!ok) {
            callback.onError("HID Device profile not supported on this device");
        }
    }

    public void stop() {
        if (hidDevice != null) {
            hidDevice.unregisterApp();
            btAdapter.closeProfileProxy(BluetoothProfile.HID_DEVICE, hidDevice);
            hidDevice = null;
        }
        registered = false;
        connectedDevice = null;
    }

    public boolean isRegistered() { return registered; }
    public boolean isConnected() { return connectedDevice != null; }
    public BluetoothDevice getConnectedDevice() { return connectedDevice; }

    /**
     * Send a single keypress (key-down then key-up) for the given character.
     */
    public boolean sendChar(char c) {
        if (!isConnected() || hidDevice == null) return false;
        byte[] hid = HidConstants.charToHid(c);
        byte modifier = hid[0];
        byte keycode  = hid[1];
        if (keycode == HidConstants.KEY_NONE) return false;

        // Key down
        byte[] report = new byte[]{modifier, 0, keycode, 0, 0, 0, 0, 0};
        boolean ok = hidDevice.sendReport(connectedDevice, 0, report);

        // Key up
        byte[] release = new byte[8];
        hidDevice.sendReport(connectedDevice, 0, release);

        return ok;
    }

    /**
     * Send a special key (Enter, Backspace, Tab, arrows, Escape, F-keys).
     */
    public boolean sendSpecialKey(byte modifier, byte keycode) {
        if (!isConnected() || hidDevice == null) return false;
        byte[] report  = new byte[]{modifier, 0, keycode, 0, 0, 0, 0, 0};
        byte[] release = new byte[8];
        hidDevice.sendReport(connectedDevice, 0, report);
        hidDevice.sendReport(connectedDevice, 0, release);
        return true;
    }

    /**
     * Type an entire string, character by character with a small delay.
     */
    public void sendString(String text, Runnable onDone) {
        new Thread(() -> {
            for (char c : text.toCharArray()) {
                sendChar(c);
                try { Thread.sleep(30); } catch (InterruptedException ignored) {}
            }
            if (onDone != null) mainHandler.post(onDone);
        }).start();
    }
}
