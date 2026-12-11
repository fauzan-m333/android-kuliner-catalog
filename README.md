# Nusantara Culinary Catalog

A native Android catalog application built with Kotlin and XML. It showcases eight Indonesian dishes and demonstrates Activity-based splash screens, Fragment navigation, RecyclerView, and ViewBinding.

**Project type:** Individual mobile programming coursework and portfolio project.  
**Application UI:** Indonesian.

## Features

- Custom `SplashActivity` with a 2.5-second delay and fade/scale logo animation.
- Eight local food entries with vector illustrations, summaries, and detail descriptions.
- RecyclerView with a custom Adapter, ViewHolder, and CardView item layout.
- Switch between a vertical list and a two-column grid.
- Home and Profile navigation using BottomNavigationView.
- Item detail navigation via Bundle arguments and Fragment back stack.
- Offline catalog data stored in local resources; no backend required.
- Demo profile and centralized string resources.

## Screenshots

| Splash | Home (list) | Menu detail |
| :---: | :---: | :---: |
| <img src="screenshots/01-splash.png" width="220" alt="Splash screen"> | <img src="screenshots/02-home-list.png" width="220" alt="Home list"> | <img src="screenshots/03-menu-detail.png" width="220" alt="Menu detail"> |

| Back navigation | Profile | Home (grid) |
| :---: | :---: | :---: |
| <img src="screenshots/04-back-navigation.png" width="220" alt="Home after system Back"> | <img src="screenshots/05-profile.png" width="220" alt="Profile"> | <img src="screenshots/06-home-grid.png" width="220" alt="Home grid"> |

Screenshots are from the original coursework emulator session, cropped to the device display. Personal identifiers and the profile photograph have been redacted for public sharing. The Back screenshot is a lower-resolution capture of the emulator screenshot preview. The public source uses a generic demo profile and may differ visually from the original profile screenshot.

## Tech stack

| Component | Technology |
| --- | --- |
| Language | Kotlin 2.0.21 |
| UI | XML, Material Components, AndroidX |
| Navigation | FragmentManager, FragmentTransaction, BottomNavigationView |
| Lists | RecyclerView, LinearLayoutManager, GridLayoutManager, CardView |
| Build | Gradle 8.9, Android Gradle Plugin 8.7.3 |
| SDK | Compile SDK 35, target SDK 34, minimum SDK 23 |
| Java target | 17 (Gradle JVM 17 or 21) |

## Project structure

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/katalogkuliner/
│   ├── activity/    # Splash and main activity
│   ├── adapter/     # RecyclerView adapter
│   ├── fragment/    # Home, detail and profile screens
│   └── model/       # Menu data and item model
└── res/
    ├── drawable/    # Local vector illustrations
    ├── layout/      # XML screens and item layout
    ├── menu/        # Bottom navigation
    └── values/      # Strings, colors and themes
```

## Run locally

1. Clone or download the repository and open its root folder in Android Studio.
2. Install Android SDK Platform 35 and SDK Build Tools 34.0.0 if requested.
3. Select a compatible Gradle JVM (17 or 21).
4. The original source archive lacks the Gradle wrapper executable scripts and JAR. Generate them using a trusted local Gradle 8.9 installation: `gradle wrapper --gradle-version 8.9`. On Windows, `setup-wrapper.ps1` can find an already downloaded Gradle 8.9 distribution and generate the wrapper.
5. Sync the Gradle project, select an emulator or Android device (API 23 or higher), and run `app`.

Once the wrapper is generated, build using `./gradlew assembleDebug` (macOS/Linux) or `gradlew.bat assembleDebug` (Windows).

## Testing and limitations

The original coursework app was successfully built and run on a Pixel API 36 emulator. Splash, home list, detail, system Back, profile and grid screens were observed during the session. The public package is reconstructed from the original source archive, with demo identity resources; it has not been rebuilt in this environment. Gradle wrapper generation still requires a trusted Gradle installation.

## What I practiced

Activity lifecycle, delayed execution, explicit Intents, fragment transactions, back-stack navigation, passing resource IDs via Bundle, custom adapters, resource-based UI, and troubleshooting Android build tooling.

## Author

GitHub: [fauzan-m333](https://github.com/fauzan-m333)
