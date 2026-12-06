package com.btkeyboard;

import android.Manifest;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

@SuppressLint("MissingPermission")
public class MainActivity extends AppCompatActivity {

    private static final int REQ_PERMISSIONS = 100;

    private BluetoothAdapter btAdapter;
    private BluetoothHidService hidService;

    // UI
    private TextView tvStatus;
    private TextView tvDevice;
    private TextView tvLog;
    private ScrollView logScroll;
    private EditText etInput;
    private Button btnSend;
    private Button btnConnect;
    private LinearLayout keyboardPanel;

    private final ActivityResultLauncher<Intent> enableBtLauncher =
        registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == RESULT_OK) startHidService();
            else toast("Bluetooth is required");
        });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bindViews();
        setupSpecialKeys();
        checkAndInit();
    }

    private void bindViews() {
        tvStatus     = findViewById(R.id.tvStatus);
        tvDevice     = findViewById(R.id.tvDevice);
        tvLog        = findViewById(R.id.tvLog);
        logScroll    = findViewById(R.id.logScroll);
        etInput      = findViewById(R.id.etInput);
        btnSend      = findViewById(R.id.btnSend);
        btnConnect   = findViewById(R.id.btnConnect);
        keyboardPanel = findViewById(R.id.keyboardPanel);

        btnSend.setOnClickListener(v -> sendText());
        btnConnect.setOnClickListener(v -> openBluetoothSettings());

        etInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND ||
                (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                sendText();
                return true;
            }
            return false;
        });
    }

    private void setupSpecialKeys() {
        // Map button IDs to their HID actions
        setupKey(R.id.btnEnter,     HidConstants.MOD_NONE, HidConstants.KEY_ENTER);
        setupKey(R.id.btnBackspace, HidConstants.MOD_NONE, HidConstants.KEY_BACKSPACE);
        setupKey(R.id.btnTab,       HidConstants.MOD_NONE, HidConstants.KEY_TAB);
        setupKey(R.id.btnEsc,       HidConstants.MOD_NONE, HidConstants.KEY_ESCAPE);
        setupKey(R.id.btnLeft,      HidConstants.MOD_NONE, HidConstants.KEY_LEFT);
        setupKey(R.id.btnRight,     HidConstants.MOD_NONE, HidConstants.KEY_RIGHT);
        setupKey(R.id.btnUp,        HidConstants.MOD_NONE, HidConstants.KEY_UP);
        setupKey(R.id.btnDown,      HidConstants.MOD_NONE, HidConstants.KEY_DOWN);
        setupKey(R.id.btnDelete,    HidConstants.MOD_NONE, HidConstants.KEY_DELETE);
        setupKey(R.id.btnF1,  HidConstants.MOD_NONE, HidConstants.KEY_F1);
        setupKey(R.id.btnF2,  HidConstants.MOD_NONE, HidConstants.KEY_F2);
        setupKey(R.id.btnF3,  HidConstants.MOD_NONE, HidConstants.KEY_F3);
        setupKey(R.id.btnF4,  HidConstants.MOD_NONE, HidConstants.KEY_F4);
        setupKey(R.id.btnF5,  HidConstants.MOD_NONE, HidConstants.KEY_F5);
        setupKey(R.id.btnF6,  HidConstants.MOD_NONE, HidConstants.KEY_F6);
        setupKey(R.id.btnF7,  HidConstants.MOD_NONE, HidConstants.KEY_F7);
        setupKey(R.id.btnF8,  HidConstants.MOD_NONE, HidConstants.KEY_F8);
        setupKey(R.id.btnF9,  HidConstants.MOD_NONE, HidConstants.KEY_F9);
        setupKey(R.id.btnF10, HidConstants.MOD_NONE, HidConstants.KEY_F10);
        setupKey(R.id.btnF11, HidConstants.MOD_NONE, HidConstants.KEY_F11);
        setupKey(R.id.btnF12, HidConstants.MOD_NONE, HidConstants.KEY_F12);

        // Ctrl+C, Ctrl+V, Ctrl+Z, Ctrl+A shortcuts
        setupKey(R.id.btnCtrlC, HidConstants.MOD_LCTRL, HidConstants.KEY_C);
        setupKey(R.id.btnCtrlV, HidConstants.MOD_LCTRL, HidConstants.KEY_V);
        setupKey(R.id.btnCtrlZ, HidConstants.MOD_LCTRL, HidConstants.KEY_Z);
        setupKey(R.id.btnCtrlA, HidConstants.MOD_LCTRL, HidConstants.KEY_A);
    }

    private void setupKey(int btnId, byte modifier, byte keycode) {
        Button btn = findViewById(btnId);
        if (btn != null) {
            btn.setOnClickListener(v -> {
                if (hidService != null && hidService.isConnected()) {
                    hidService.sendSpecialKey(modifier, keycode);
                    log("Sent: " + btn.getText());
                } else {
                    toast("Not connected");
                }
            });
        }
    }

    private void sendText() {
        String text = etInput.getText().toString();
        if (text.isEmpty()) return;
        if (hidService == null || !hidService.isConnected()) {
            toast("Not connected to any device");
            return;
        }
        log("Sending: " + text);
        etInput.setText("");
        btnSend.setEnabled(false);
        hidService.sendString(text, () -> {
            btnSend.setEnabled(true);
            log("Done sending");
        });
    }

    private void checkAndInit() {
        BluetoothManager bm = (BluetoothManager) getSystemService(BLUETOOTH_SERVICE);
        if (bm == null) { toast("No Bluetooth manager"); return; }
        btAdapter = bm.getAdapter();
        if (btAdapter == null) { toast("Bluetooth not supported"); return; }

        String[] perms = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
            ? new String[]{Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN}
            : new String[]{Manifest.permission.BLUETOOTH, Manifest.permission.BLUETOOTH_ADMIN};

        boolean allGranted = true;
        for (String p : perms) {
            if (ActivityCompat.checkSelfPermission(this, p) != PackageManager.PERMISSION_GRANTED) {
                allGranted = false; break;
            }
        }

        if (!allGranted) {
            ActivityCompat.requestPermissions(this, perms, REQ_PERMISSIONS);
        } else {
            initBluetooth();
        }
    }

    @Override
    public void onRequestPermissionsResult(int req, @NonNull String[] perms, @NonNull int[] results) {
        super.onRequestPermissionsResult(req, perms, results);
        if (req == REQ_PERMISSIONS) {
            boolean ok = true;
            for (int r : results) if (r != PackageManager.PERMISSION_GRANTED) { ok = false; break; }
            if (ok) initBluetooth();
            else toast("Bluetooth permissions are required");
        }
    }

    private void initBluetooth() {
        if (!btAdapter.isEnabled()) {
            enableBtLauncher.launch(new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE));
        } else {
            startHidService();
        }
    }

    private void startHidService() {
        hidService = new BluetoothHidService(this, btAdapter, new BluetoothHidService.Callback() {
            @Override public void onRegistered() {
                setStatus("Ready — pair your laptop via Bluetooth", false);
                log("HID keyboard registered. Now pair your laptop to this phone.");
                btnConnect.setEnabled(true);
            }
            @Override public void onUnregistered() {
                setStatus("HID unregistered", false);
            }
            @Override public void onDeviceConnected(BluetoothDevice device) {
                String name = device.getName() != null ? device.getName() : device.getAddress();
                setStatus("Connected ✓", true);
                tvDevice.setText("Device: " + name);
                tvDevice.setVisibility(View.VISIBLE);
                keyboardPanel.setVisibility(View.VISIBLE);
                log("Connected to: " + name);
                toast("Connected to " + name);
            }
            @Override public void onDeviceDisconnected(BluetoothDevice device) {
                setStatus("Disconnected", false);
                tvDevice.setVisibility(View.GONE);
                keyboardPanel.setVisibility(View.GONE);
                log("Disconnected");
            }
            @Override public void onError(String message) {
                setStatus("Error: " + message, false);
                log("ERROR: " + message);
                toast(message);
            }
        });
        hidService.start();
        setStatus("Initializing HID...", false);
    }

    private void openBluetoothSettings() {
        startActivity(new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS));
        log("Opening Bluetooth settings — pair your laptop from there");
    }

    private void setStatus(String msg, boolean connected) {
        tvStatus.setText(msg);
        tvStatus.setTextColor(getColor(connected ? R.color.green : R.color.orange));
    }

    private void log(String msg) {
        runOnUiThread(() -> {
            tvLog.append(msg + "\n");
            logScroll.post(() -> logScroll.fullScroll(View.FOCUS_DOWN));
        });
    }

    private void toast(String msg) {
        runOnUiThread(() -> Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (hidService != null) hidService.stop();
    }
}
