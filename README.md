# ChessMaster

An Android app that teaches chess through real game situations, with an AI tutor that plays at your level and keeps bringing back the positions where you make mistakes.

## Project layout

- `app/`: the Android app (Kotlin, Jetpack Compose).
- `core/featureflags/`: the on/off switch for every feature. Add a feature by adding an entry to `Feature.kt`.

## Building

Every push and pull request is built by GitHub Actions. The debug APK is attached to each run as `chessmaster-debug-apk`, and you can install it on an Android phone.

Locally: `./gradlew assembleDebug` (needs JDK 17 and the Android SDK).
