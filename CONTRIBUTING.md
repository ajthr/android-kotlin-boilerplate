# Contributing

## Local setup

1. Install JDK 17+ (JDK 21 recommended) and Android SDK (API 36 / build-tools 35.0.0).
2. Set `local.properties` (do not commit):

   ```properties
   sdk.dir=D:/Android/Sdk
   ```

3. Build:

   ```powershell
   .\gradlew.bat --no-daemon --max-workers=1 :app:assembleDebug
   ```

## Before opening a PR

- Keep changes focused and small.
- Run unit tests: `.\gradlew.bat --no-daemon --max-workers=1 :app:testDebugUnitTest`
- Avoid committing generated/local files (`local.properties`, `.gradle/`, `build/`, IDE files, keystores).
