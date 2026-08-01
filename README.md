# Iris – Smart Device Controller

Iris is a modern Android application that works as a personal AI-powered device controller capable of controlling various Android system functions.

## Features

* **Audio:** Control Media, Ring, Alarm, and Notification volumes.
* **Display:** Shortcuts for brightness and other display settings.
* **Connectivity:** Shortcuts for Wi-Fi, Bluetooth, Mobile Network, etc.
* **Flashlight:** Toggle device flashlight.
* **System Settings:** Quick buttons for various system settings.
* **Device Information:** View Battery, RAM, OS version, and more.

## Architecture

* **UI:** Jetpack Compose with Material 3.
* **Architecture Pattern:** MVVM (Model-View-ViewModel) + Clean Architecture principles.
* **Dependency Injection:** Dagger Hilt.
* **Local Storage:** Room Database and DataStore.
* **Asynchronous Programming:** Kotlin Coroutines & Flow.
* **Navigation:** Navigation Compose.

## Build Instructions

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle.
4. Run the app on a connected device or emulator.

Alternatively, you can build an APK from the command line:

```bash
./gradlew assembleDebug
./gradlew assembleRelease
```

## Permissions

Iris requests necessary permissions gracefully depending on the feature being used (e.g., Camera for flashlight, Modify Audio Settings for volume).

## License

This project is open source and available under standard open source licensing terms.
