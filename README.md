# HelloAndroid

A minimal Android app built with Kotlin and Jetpack Compose: a greeting, a tap
counter, and Material 3 theming (with Material You dynamic colour on Android 12+).

## Requirements

- JDK 17 or newer
- Android SDK with platform 35 (Android Studio installs this for you)

The Gradle wrapper pins Gradle 8.14.3, so no local Gradle install is needed.

## Building

```bash
./gradlew assembleDebug      # debug APK -> app/build/outputs/apk/debug/
./gradlew test               # JVM unit tests
./gradlew installDebug       # install onto a connected device or emulator
```

If Gradle cannot find your SDK, either set `ANDROID_HOME` or create a
`local.properties` file in the project root:

```properties
sdk.dir=/path/to/Android/sdk
```

`local.properties` is machine-specific and is intentionally git-ignored.

Opening the project in Android Studio also works — use **Open**, select the
project root, and let it sync.

## Continuous integration

`.github/workflows/android.yml` runs the unit tests and assembles the debug APK
on every push and pull request. The APK is published as the `app-debug-apk`
build artifact, so you can download an installable build from the Actions run
without building locally.

## Project layout

| Path | Contents |
| --- | --- |
| `app/src/main/java/com/example/hello/MainActivity.kt` | Activity and Compose UI |
| `app/src/main/java/com/example/hello/Greeting.kt` | Pure presentation logic |
| `app/src/main/java/com/example/hello/ui/theme/` | Material 3 colour, type, theme |
| `app/src/test/java/com/example/hello/GreetingTest.kt` | JVM unit tests |
| `gradle/libs.versions.toml` | Dependency version catalog |
