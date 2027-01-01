# Gallery PiP

A minimal Android photo viewer with Picture-in-Picture mode.

## Requirements
- Android 8.0 (API 26) or newer
- JDK 17
- Android SDK Platform 35

## Build
Run `gradle assembleDebug`. The debug APK is at `app/build/outputs/apk/debug/app-debug.apk`.

GitHub Actions builds the debug APK automatically on every push to `main`. You can also start it manually from **Actions → Build Gallery PiP APK → Run workflow**. Download the artifact named **GalleryPiP-debug-apk**.

## Current scope
Initial minimal implementation: choose one image using Android's system picker, preview it, and enter Picture-in-Picture. This project has not yet been tested on physical devices.
