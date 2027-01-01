# WOLF RUSSIA Launcher

Android launcher prototype built with Kotlin and Jetpack Compose.

## Current build

- Dark WOLF RUSSIA interface with temporary wolf-themed launcher icon.
- Server address configured: `5.182.4.101:4445` (not yet queried).
- CRMP / SA-MP 0.3.7 target noted in the interface.
- GitHub Actions builds a debug APK on every push to `main`.

## Game client integration status

The SA-MP Mobile v2.10 source is being evaluated as the native client base:
https://github.com/JohnPeriaX/samp-mobile-gtasa-v2.10

This repository currently contains the WOLF RUSSIA launcher UI only. The native SA-MP client has **not** yet been merged, and PLAY does not launch a game. The client build requires a legally obtained GTA:SA Android v2.10 package and game data, plus the upstream Android NDK/CMake/Python build environment. Server compatibility with this specific CRMP 0.3.7 server must be tested before claiming it works.

Do not commit proprietary GTA files, OBB data, signing keys, or credentials. Preserve upstream GPL-3.0 and third-party notices when integrating or redistributing client source.

## Build APK

Open the Actions tab and download the `WOLF-RUSSIA-debug-apk` artifact from a successful run.

Minimum Android version: Android 8.0 (API 26).
