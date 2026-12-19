# Development

## Prerequisites

- JDK 17 or 21
- Android SDK (API 36, Build-Tools 35.0.0, platform-tools)
- Android emulator or physical device

## Local environment (example)

```powershell
$env:JAVA_HOME = ''C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot''
$env:ANDROID_HOME = ''D:\Android\Sdk''
$env:ANDROID_AVD_HOME = ''D:\Android\avd''
$env:GRADLE_USER_HOME = ''D:\Android\.gradle''
```

## Start emulator

```powershell
$env:ANDROID_HOME = ''D:\Android\Sdk''
$env:ANDROID_AVD_HOME = ''D:\Android\avd''
& "$env:ANDROID_HOME\emulator\emulator.exe" -avd Pixel_API36 -gpu swiftshader_indirect
```

## Build and run debug app

```powershell
$env:JAVA_HOME = ''C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot''
$env:ANDROID_HOME = ''D:\Android\Sdk''
$env:GRADLE_USER_HOME = ''D:\Android\.gradle''
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:Path"

adb wait-for-device
cd D:\Android\Projects\JetpackComposeStarter
.\gradlew.bat --no-daemon --max-workers=1 :app:installDebug
adb shell am start -n com.example.jetpackcomposestarter/.MainActivity
```

## Tests

```powershell
.\gradlew.bat --no-daemon --max-workers=1 :app:testDebugUnitTest
```
