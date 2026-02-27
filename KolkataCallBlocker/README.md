# Kolkata Call Blocker

A minimal Android utility app that silently blocks all incoming calls starting with the Kolkata STD code **033**.

## Blocked Prefixes

The app blocks calls from numbers starting with:
- `033` (local Kolkata landline format)
- `+9133` (international format)
- `9133` (national format without +)

Blocked calls are kept in the call log but the notification is suppressed, so you won't be disturbed.

## How to Open in Android Studio

1. Download and install [Android Studio](https://developer.android.com/studio) (Arctic Fox or newer).
2. Open Android Studio and select **File → Open**.
3. Navigate to the `KolkataCallBlocker` folder and click **OK**.
4. Android Studio will detect the Gradle project and begin syncing. Wait for the sync to complete.
5. If prompted to install missing SDK components or accept licenses, do so.

## How to Build the APK

### Debug APK (for testing)

1. In Android Studio, go to **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
2. Wait for the build to finish. A notification will appear with a link to the APK location.
3. The debug APK will be at: `app/build/outputs/apk/debug/app-debug.apk`

### From command line

```bash
cd KolkataCallBlocker
./gradlew assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## How to Enable USB Debugging on Your Phone

1. Go to **Settings → About Phone**.
2. Tap **Build Number** 7 times until you see "You are now a developer!".
3. Go back to **Settings → System → Developer Options** (location may vary by manufacturer).
4. Enable **USB Debugging**.
5. Connect your phone to your computer via USB cable.
6. When prompted on the phone, tap **Allow** to authorize the computer for USB debugging.

## How to Sideload (Install) the APK

### Method 1: Using Android Studio

1. Connect your phone via USB with USB debugging enabled.
2. Select your device from the device dropdown in Android Studio.
3. Click the **Run** button (green play icon) or press `Shift+F10`.
4. The app will be installed and launched automatically.

### Method 2: Using ADB command line

```bash
# Verify your device is connected
adb devices

# Install the APK
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Method 3: Manual sideload

1. Copy the APK file to your phone (via USB, email, or cloud storage).
2. On your phone, go to **Settings → Security** and enable **Install from Unknown Sources** (or grant permission to the file manager app on Android 8+).
3. Open the APK file on your phone and tap **Install**.

## How to Activate the Call Blocker

1. Open the **Kolkata Call Blocker** app.
2. Tap the **Activate Call Blocker** button.
3. A system dialog will ask you to set this app as your Call Screening service — tap **Allow** or **Set as default**.
4. The status will change to "✅ Call Blocker Active".

Once activated, all incoming calls from Kolkata numbers (033 prefix) will be silently rejected.

## Requirements

- Android 10 (API 29) or higher
- No special permissions needed beyond the Call Screening role
