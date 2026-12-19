# JetpackComposeStarter

A minimal Android starter template built with **Kotlin** and **Jetpack Compose (Material 3)**.

It provides a clean single-screen starter app (logo + starter message + source link) that you can copy and rename for new Android projects.

## Current app state

- Single centered starter screen (`StarterScreen`)
- App logo rendered from a vector drawable (`ic_app_logo`)
- Starter text: `Edit MainActivity.kt and save to reload.`
- Clickable `GitHub source` link to: https://github.com/ajthr/android-boilerplate
- Material 3 theme setup
- Basic ViewModel + unit/instrumentation test scaffolding included

## Stack

- Kotlin `2.3.10`
- Android Gradle Plugin `8.13.2`
- Gradle Wrapper `8.13`
- Compose BOM `2025.10.01`
- AndroidX Core/Lifecycle/Activity Compose
- Material 3

## Project details

- **Package:** `com.example.jetpackcomposestarter`
- **Min SDK:** 29
- **Target/Compile SDK:** 36
- **Java:** 17

## Project structure

```text
app/src/main/java/com/example/jetpackcomposestarter/
  MainActivity.kt
  ui/
    App.kt          # Starter UI (logo, text, GitHub link)
    Theme.kt        # Material 3 theme
    HomeViewModel.kt
docs/               # Project documentation
```

## Getting started

### Prerequisites

- JDK 17 or 21 (`JAVA_HOME` set)
- Android SDK (platform-tools, Android API 36, build-tools 35.0.0)
- Android emulator/device (or Android Studio)

### Configure SDK path

Create/update `local.properties` in the project root (do not commit it):

```properties
sdk.dir=D:/Android/Sdk
```

Use your local SDK path.

## Build

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot'
$env:ANDROID_HOME = 'D:\Android\Sdk'
$env:GRADLE_USER_HOME = 'D:\Android\.gradle'

cd D:\Android\Projects\JetpackComposeStarter
.\gradlew.bat --no-daemon --max-workers=1 :app:assembleDebug
```

APK output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Run on emulator

### Terminal 1 - start emulator

```powershell
$env:ANDROID_HOME = 'D:\Android\Sdk'
$env:ANDROID_AVD_HOME = 'D:\Android\avd'
& "$env:ANDROID_HOME\emulator\emulator.exe" -avd Pixel_API36 -gpu swiftshader_indirect
```

### Terminal 2 - install and launch app

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot'
$env:ANDROID_HOME = 'D:\Android\Sdk'
$env:GRADLE_USER_HOME = 'D:\Android\.gradle'
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:Path"

adb wait-for-device
adb devices -l
adb shell getprop sys.boot_completed

cd D:\Android\Projects\JetpackComposeStarter
.\gradlew.bat --no-daemon --max-workers=1 :app:installDebug
adb shell am start -n com.example.jetpackcomposestarter/.MainActivity
```

## Tests

```powershell
.\gradlew.bat --no-daemon --max-workers=1 :app:testDebugUnitTest
```

Instrumentation (requires a connected booted device/emulator):

```powershell
.\gradlew.bat --no-daemon --max-workers=1 :app:connectedDebugAndroidTest
```

## Docs

- `docs/README.md` - docs index
- `docs/development.md` - local development/run notes

## License

This project is licensed under the Apache License 2.0. See [LICENSE](LICENSE).
