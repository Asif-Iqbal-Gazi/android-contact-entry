# Contact Entry

An Android app that collects a validated full name and pre-fills it into the system Contacts editor.

## Screenshot

![App screenshot](screenshots/screenshot.png)

## Features

- **Name validation** — requires at least a first and last name (two words) before proceeding
- **Activity Results API** — uses the modern `registerForActivityResult` pattern instead of the deprecated `onActivityResult`
- **State persistence** — survives rotation and process death via `onSaveInstanceState`
- **Contacts integration** — launches the system contact editor with the entered name pre-populated

## How it works

1. Tap **Enter Name** to open the input screen
2. Type a full name (first + last) and press Done on the keyboard
3. The **Add to Contacts** button becomes enabled once a valid name is returned
4. Tap **Add to Contacts** to open the system Contacts app with the name pre-filled

## Tech stack

- Java
- AndroidX AppCompat, ConstraintLayout
- Material Components
- Activity Results API (`ActivityResultLauncher`)

## Requirements

- Android 7.0+ (API 24)
- `WRITE_CONTACTS` and `READ_CONTACTS` permissions (prompted at runtime on Android 6+)

## Build

Open in Android Studio Ladybug or later and sync Gradle.

```
compileSdk  35
minSdk      24
targetSdk   35
AGP         9.1.0
Gradle      9.3.1
```
