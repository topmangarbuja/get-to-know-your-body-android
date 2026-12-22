# Get To Know Your Body (Android)

> 2019 coursework project — archived and not actively maintained.

An Android app that tracks daily food intake and exercise, plus an end-of-day energy level (0–100), to help build awareness of how diet and routine affect energy.

## Features
- Track daily intake (e.g. breakfast/lunch/dinner/snacks) and exercise entries (default categories: breakfast, lunch, dinner, snacks, exercise; customizable)
- Add, update, and delete entry categories
- Record/update a daily energy level (0–100) with notes
- View history by date (calendar view)
- Export and share the 3 SQLite tables (Category, DailyIntake, EnergyLevel) as CSV files
- Local storage using SQLite

## Screenshots

| Category & Daily Intake | Energy Level & Calendar | Share Files |
| --- | --- | --- |
| ![Category and Daily Intake demo](docs/screenshots/category-and-daily-intake.gif) | ![Energy Level and Calendar demo](docs/screenshots/energy-level-and-calendar.gif) | ![Share Files demo](docs/screenshots/share-files.gif) |

## Tech / Platform
- Java, Android (Android Studio 3.5 project)
- Min SDK 15 (Android 4.0.3) / Target SDK 29
- SQLite (`SQLiteOpenHelper`), RecyclerView + CardView, TabLayout/ViewPager

## Repository Contents
- `SourceCode/GetToKnowYourBody/` — Android Studio project source
- `ApkFile/` — prebuilt APK

## Running the Source
1. Copy `SourceCode/GetToKnowYourBody/` into your Android Studio projects folder (or open it directly).
2. Open the project in Android Studio (built with Android Studio 3.5; newer versions may require Gradle/Android Gradle Plugin updates).
3. Run on an emulator or an Android device (Android 4.0.3+).

## Installing the APK
Install `ApkFile/GetToKnowYourBody.apk` on an Android device. You may need to allow installation of unknown apps from the source.

## Known Limitations
- No foreign-key constraint between `Category` and `DailyIntake`; deleting a category that is referenced by daily intake records can crash the app when loading the main screen.
- Archived 2019 coursework; dependencies and tooling are outdated and may not build as-is on modern Android Studio.

## License
See [LICENSE](LICENSE).
