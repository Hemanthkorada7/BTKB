package com.btkeyboard;

/**
 * HID Report Descriptor for a standard keyboard.
 * This tells the host (laptop) exactly what kind of HID device we are.
 */
public class HidConstants {

    // Standard USB HID keyboard report descriptor
    public static final byte[] KEYBOARD_REPORT_DESCRIPTOR = new byte[]{
        (byte)0x05, (byte)0x01,  // Usage Page (Generic Desktop)
        (byte)0x09, (byte)0x06,  // Usage (Keyboard)
        (byte)0xA1, (byte)0x01,  // Collection (Application)

        // Modifier keys (Ctrl, Shift, Alt, GUI)
        (byte)0x05, (byte)0x07,  // Usage Page (Key Codes)
        (byte)0x19, (byte)0xE0,  // Usage Minimum (224)
        (byte)0x29, (byte)0xE7,  // Usage Maximum (231)
        (byte)0x15, (byte)0x00,  // Logical Minimum (0)
        (byte)0x25, (byte)0x01,  // Logical Maximum (1)
        (byte)0x75, (byte)0x01,  // Report Size (1)
        (byte)0x95, (byte)0x08,  // Report Count (8)
        (byte)0x81, (byte)0x02,  // Input (Data, Variable, Absolute) - modifier byte

        // Reserved byte
        (byte)0x95, (byte)0x01,  // Report Count (1)
        (byte)0x75, (byte)0x08,  // Report Size (8)
        (byte)0x81, (byte)0x03,  // Input (Constant) - reserved byte

        // LEDs (NumLock, CapsLock, ScrollLock)
        (byte)0x95, (byte)0x05,  // Report Count (5)
        (byte)0x75, (byte)0x01,  // Report Size (1)
        (byte)0x05, (byte)0x08,  // Usage Page (LEDs)
        (byte)0x19, (byte)0x01,  // Usage Minimum (1)
        (byte)0x29, (byte)0x05,  // Usage Maximum (5)
        (byte)0x91, (byte)0x02,  // Output (Data, Variable, Absolute) - LED report
        (byte)0x95, (byte)0x01,  // Report Count (1)
        (byte)0x75, (byte)0x03,  // Report Size (3)
        (byte)0x91, (byte)0x03,  // Output (Constant) - padding

        // Key array (up to 6 simultaneous keys)
        (byte)0x95, (byte)0x06,  // Report Count (6)
        (byte)0x75, (byte)0x08,  // Report Size (8)
        (byte)0x15, (byte)0x00,  // Logical Minimum (0)
        (byte)0x25, (byte)0x65,  // Logical Maximum (101)
        (byte)0x05, (byte)0x07,  // Usage Page (Key Codes)
        (byte)0x19, (byte)0x00,  // Usage Minimum (0)
        (byte)0x29, (byte)0x65,  // Usage Maximum (101)
        (byte)0x81, (byte)0x00,  // Input (Data, Array) - key array
        (byte)0xC0               // End Collection
    };

    // Modifier key bits
    public static final byte MOD_NONE       = 0x00;
    public static final byte MOD_LCTRL      = 0x01;
    public static final byte MOD_LSHIFT     = 0x02;
    public static final byte MOD_LALT       = 0x04;
    public static final byte MOD_LGUI       = 0x08;
    public static final byte MOD_RCTRL      = 0x10;
    public static final byte MOD_RSHIFT     = 0x20;
    public static final byte MOD_RALT       = 0x40;
    public static final byte MOD_RGUI       = (byte)0x80;

    // HID keycodes for common keys
    public static final byte KEY_NONE       = 0x00;
    public static final byte KEY_A          = 0x04;
    public static final byte KEY_B          = 0x05;
    public static final byte KEY_C          = 0x06;
    public static final byte KEY_D          = 0x07;
    public static final byte KEY_E          = 0x08;
    public static final byte KEY_F          = 0x09;
    public static final byte KEY_G          = 0x0A;
    public static final byte KEY_H          = 0x0B;
    public static final byte KEY_I          = 0x0C;
    public static final byte KEY_J          = 0x0D;
    public static final byte KEY_K          = 0x0E;
    public static final byte KEY_L          = 0x0F;
    public static final byte KEY_M          = 0x10;
    public static final byte KEY_N          = 0x11;
    public static final byte KEY_O          = 0x12;
    public static final byte KEY_P          = 0x13;
    public static final byte KEY_Q          = 0x14;
    public static final byte KEY_R          = 0x15;
    public static final byte KEY_S          = 0x16;
    public static final byte KEY_T          = 0x17;
    public static final byte KEY_U          = 0x18;
    public static final byte KEY_V          = 0x19;
    public static final byte KEY_W          = 0x1A;
    public static final byte KEY_X          = 0x1B;
    public static final byte KEY_Y          = 0x1C;
    public static final byte KEY_Z          = 0x1D;
    public static final byte KEY_1          = 0x1E;
    public static final byte KEY_2          = 0x1F;
    public static final byte KEY_3          = 0x20;
    public static final byte KEY_4          = 0x21;
    public static final byte KEY_5          = 0x22;
    public static final byte KEY_6          = 0x23;
    public static final byte KEY_7          = 0x24;
    public static final byte KEY_8          = 0x25;
    public static final byte KEY_9          = 0x26;
    public static final byte KEY_0          = 0x27;
    public static final byte KEY_ENTER      = 0x28;
    public static final byte KEY_ESCAPE     = 0x29;
    public static final byte KEY_BACKSPACE  = 0x2A;
    public static final byte KEY_TAB        = 0x2B;
    public static final byte KEY_SPACE      = 0x2C;
    public static final byte KEY_MINUS      = 0x2D;
    public static final byte KEY_EQUAL      = 0x2E;
    public static final byte KEY_LEFTBRACE  = 0x2F;
    public static final byte KEY_RIGHTBRACE = 0x30;
    public static final byte KEY_BACKSLASH  = 0x31;
    public static final byte KEY_SEMICOLON  = 0x33;
    public static final byte KEY_APOSTROPHE = 0x34;
    public static final byte KEY_GRAVE      = 0x35;
    public static final byte KEY_COMMA      = 0x36;
    public static final byte KEY_DOT        = 0x37;
    public static final byte KEY_SLASH      = 0x38;
    public static final byte KEY_CAPSLOCK   = 0x39;
    public static final byte KEY_F1         = 0x3A;
    public static final byte KEY_F2         = 0x3B;
    public static final byte KEY_F3         = 0x3C;
    public static final byte KEY_F4         = 0x3D;
    public static final byte KEY_F5         = 0x3E;
    public static final byte KEY_F6         = 0x3F;
    public static final byte KEY_F7         = 0x40;
    public static final byte KEY_F8         = 0x41;
    public static final byte KEY_F9         = 0x42;
    public static final byte KEY_F10        = 0x43;
    public static final byte KEY_F11        = 0x44;
    public static final byte KEY_F12        = 0x45;
    public static final byte KEY_DELETE     = 0x4C;
    public static final byte KEY_RIGHT      = 0x4F;
    public static final byte KEY_LEFT       = 0x50;
    public static final byte KEY_DOWN       = 0x51;
    public static final byte KEY_UP         = 0x52;

    /**
     * Convert a Java char to [modifier, keycode] pair.
     * Returns byte[2]: {modifier, keycode}
     */
    public static byte[] charToHid(char c) {
        switch (c) {
            case 'a': return new byte[]{MOD_NONE, KEY_A};
            case 'b': return new byte[]{MOD_NONE, KEY_B};
            case 'c': return new byte[]{MOD_NONE, KEY_C};
            case 'd': return new byte[]{MOD_NONE, KEY_D};
            case 'e': return new byte[]{MOD_NONE, KEY_E};
            case 'f': return new byte[]{MOD_NONE, KEY_F};
            case 'g': return new byte[]{MOD_NONE, KEY_G};
            case 'h': return new byte[]{MOD_NONE, KEY_H};
            case 'i': return new byte[]{MOD_NONE, KEY_I};
            case 'j': return new byte[]{MOD_NONE, KEY_J};
            case 'k': return new byte[]{MOD_NONE, KEY_K};
            case 'l': return new byte[]{MOD_NONE, KEY_L};
            case 'm': return new byte[]{MOD_NONE, KEY_M};
            case 'n': return new byte[]{MOD_NONE, KEY_N};
            case 'o': return new byte[]{MOD_NONE, KEY_O};
            case 'p': return new byte[]{MOD_NONE, KEY_P};
            case 'q': return new byte[]{MOD_NONE, KEY_Q};
            case 'r': return new byte[]{MOD_NONE, KEY_R};
            case 's': return new byte[]{MOD_NONE, KEY_S};
            case 't': return new byte[]{MOD_NONE, KEY_T};
            case 'u': return new byte[]{MOD_NONE, KEY_U};
            case 'v': return new byte[]{MOD_NONE, KEY_V};
            case 'w': return new byte[]{MOD_NONE, KEY_W};
            case 'x': return new byte[]{MOD_NONE, KEY_X};
            case 'y': return new byte[]{MOD_NONE, KEY_Y};
            case 'z': return new byte[]{MOD_NONE, KEY_Z};
            case 'A': return new byte[]{MOD_LSHIFT, KEY_A};
            case 'B': return new byte[]{MOD_LSHIFT, KEY_B};
            case 'C': return new byte[]{MOD_LSHIFT, KEY_C};
            case 'D': return new byte[]{MOD_LSHIFT, KEY_D};
            case 'E': return new byte[]{MOD_LSHIFT, KEY_E};
            case 'F': return new byte[]{MOD_LSHIFT, KEY_F};
            case 'G': return new byte[]{MOD_LSHIFT, KEY_G};
            case 'H': return new byte[]{MOD_LSHIFT, KEY_H};
            case 'I': return new byte[]{MOD_LSHIFT, KEY_I};
            case 'J': return new byte[]{MOD_LSHIFT, KEY_J};
            case 'K': return new byte[]{MOD_LSHIFT, KEY_K};
            case 'L': return new byte[]{MOD_LSHIFT, KEY_L};
            case 'M': return new byte[]{MOD_LSHIFT, KEY_M};
            case 'N': return new byte[]{MOD_LSHIFT, KEY_N};
            case 'O': return new byte[]{MOD_LSHIFT, KEY_O};
            case 'P': return new byte[]{MOD_LSHIFT, KEY_P};
            case 'Q': return new byte[]{MOD_LSHIFT, KEY_Q};
            case 'R': return new byte[]{MOD_LSHIFT, KEY_R};
            case 'S': return new byte[]{MOD_LSHIFT, KEY_S};
            case 'T': return new byte[]{MOD_LSHIFT, KEY_T};
            case 'U': return new byte[]{MOD_LSHIFT, KEY_U};
            case 'V': return new byte[]{MOD_LSHIFT, KEY_V};
            case 'W': return new byte[]{MOD_LSHIFT, KEY_W};
            case 'X': return new byte[]{MOD_LSHIFT, KEY_X};
            case 'Y': return new byte[]{MOD_LSHIFT, KEY_Y};
            case 'Z': return new byte[]{MOD_LSHIFT, KEY_Z};
            case '1': return new byte[]{MOD_NONE, KEY_1};
            case '2': return new byte[]{MOD_NONE, KEY_2};
            case '3': return new byte[]{MOD_NONE, KEY_3};
            case '4': return new byte[]{MOD_NONE, KEY_4};
            case '5': return new byte[]{MOD_NONE, KEY_5};
            case '6': return new byte[]{MOD_NONE, KEY_6};
            case '7': return new byte[]{MOD_NONE, KEY_7};
            case '8': return new byte[]{MOD_NONE, KEY_8};
            case '9': return new byte[]{MOD_NONE, KEY_9};
            case '0': return new byte[]{MOD_NONE, KEY_0};
            case '!': return new byte[]{MOD_LSHIFT, KEY_1};
            case '@': return new byte[]{MOD_LSHIFT, KEY_2};
            case '#': return new byte[]{MOD_LSHIFT, KEY_3};
            case '$': return new byte[]{MOD_LSHIFT, KEY_4};
            case '%': return new byte[]{MOD_LSHIFT, KEY_5};
            case '^': return new byte[]{MOD_LSHIFT, KEY_6};
            case '&': return new byte[]{MOD_LSHIFT, KEY_7};
            case '*': return new byte[]{MOD_LSHIFT, KEY_8};
            case '(': return new byte[]{MOD_LSHIFT, KEY_9};
            case ')': return new byte[]{MOD_LSHIFT, KEY_0};
            case ' ': return new byte[]{MOD_NONE, KEY_SPACE};
            case '\n': return new byte[]{MOD_NONE, KEY_ENTER};
            case '\t': return new byte[]{MOD_NONE, KEY_TAB};
            case '-': return new byte[]{MOD_NONE, KEY_MINUS};
            case '_': return new byte[]{MOD_LSHIFT, KEY_MINUS};
            case '=': return new byte[]{MOD_NONE, KEY_EQUAL};
            case '+': return new byte[]{MOD_LSHIFT, KEY_EQUAL};
            case '[': return new byte[]{MOD_NONE, KEY_LEFTBRACE};
            case '{': return new byte[]{MOD_LSHIFT, KEY_LEFTBRACE};
            case ']': return new byte[]{MOD_NONE, KEY_RIGHTBRACE};
            case '}': return new byte[]{MOD_LSHIFT, KEY_RIGHTBRACE};
            case '\\': return new byte[]{MOD_NONE, KEY_BACKSLASH};
            case '|': return new byte[]{MOD_LSHIFT, KEY_BACKSLASH};
            case ';': return new byte[]{MOD_NONE, KEY_SEMICOLON};
            case ':': return new byte[]{MOD_LSHIFT, KEY_SEMICOLON};
            case '\'': return new byte[]{MOD_NONE, KEY_APOSTROPHE};
            case '"': return new byte[]{MOD_LSHIFT, KEY_APOSTROPHE};
            case '`': return new byte[]{MOD_NONE, KEY_GRAVE};
            case '~': return new byte[]{MOD_LSHIFT, KEY_GRAVE};
            case ',': return new byte[]{MOD_NONE, KEY_COMMA};
            case '<': return new byte[]{MOD_LSHIFT, KEY_COMMA};
            case '.': return new byte[]{MOD_NONE, KEY_DOT};
            case '>': return new byte[]{MOD_LSHIFT, KEY_DOT};
            case '/': return new byte[]{MOD_NONE, KEY_SLASH};
            case '?': return new byte[]{MOD_LSHIFT, KEY_SLASH};
            default:  return new byte[]{MOD_NONE, KEY_NONE};
        }
    }
}
