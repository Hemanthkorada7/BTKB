# 📱 BT Keyboard — Phone as Bluetooth Keyboard for Laptop

Use your Android phone as a wireless Bluetooth keyboard for your laptop or PC.

## Requirements
- Android **9.0 (Pie) or higher** — the Bluetooth HID Device profile is required
- Laptop/PC with Bluetooth

---

## 🚀 How to Build the APK using GitHub Actions (easiest)

### Step 1 — Upload to GitHub
1. Create a new **public or private** GitHub repository
2. Upload all these files to it (drag & drop in browser, or use git)

### Step 2 — GitHub Actions builds it automatically
- Every time you push, GitHub Actions runs `.github/workflows/build.yml`
- It builds the APK and saves it as a downloadable artifact

### Step 3 — Download the APK
1. Go to your repo → click **Actions** tab
2. Click the latest workflow run
3. Scroll down to **Artifacts**
4. Download **BT-Keyboard-release** (this is the one to install)

### Step 4 — Install on your phone
1. Transfer the APK to your Android phone (email, Google Drive, USB)
2. On your phone: Settings → Security → enable **Install from unknown sources**
3. Open the APK file and install it

---

## 📲 How to Use

### First-time pairing:
1. Open **BT Keyboard** app on your phone
2. Tap **"Open Bluetooth Settings to Pair Laptop"**
3. On your **laptop**, open Bluetooth settings and search for devices
4. You'll see **"BT Keyboard"** appear — click it to pair
5. Accept the pairing on both devices

### After pairing:
- The app shows **"Connected ✓"**
- Type text in the input box and tap **Send** — it appears on your laptop
- Use the special key buttons: arrows, Enter, Backspace, Ctrl+C/V/Z, F1–F12

---

## 🔧 Troubleshooting

| Problem | Fix |
|--------|-----|
| "HID Device profile not supported" | Your phone is below Android 9, or the manufacturer disabled HID |
| Laptop doesn't see the phone | Make sure both Bluetooth are ON; try removing old pairings |
| App connects but keys don't work | Unpair and re-pair; some laptops need a reboot after first pair |
| Characters are wrong | The app uses US keyboard layout keycodes |

---

## 🏗 Build Locally (optional)

```bash
# Requires Android Studio or Android SDK + JDK 17
./gradlew assembleDebug
# APK at: app/build/outputs/apk/debug/app-debug.apk
```
