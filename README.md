# Nayi Shuruaat 365 – Android source project

A mobile-first, offline-first Android habit and routine tracker built with Kotlin and Jetpack Compose.

![Build Android APK](https://github.com/codebyrahulsahu/Nayi-shuruaat/actions/workflows/android.yml/badge.svg)

**Build status:** the debug APK builds successfully in CI (see `BUILD_STATUS.txt` for the run link and the
compile fix that was required).

## Included in this starter release

- Hindi and English UI labels
- Dark, Light, and System appearance modes
- Home dashboard with day count and today's checklist
- Editable routines: add, edit, enable/disable, and delete custom routines
- Default routines that become active progressively by journey day
- Daily completion history stored locally on the device
- Basic progress view, weekly completion bars, weight entries, and water logging
- 12-month journey milestones
- JSON backup export and restore using Android's document picker

## Repository layout

```
app/src/main/java/com/nayishuruaat365/app/MainActivity.kt   # poora app (Compose UI + SharedPreferences store)
app/src/main/res/                                           # app icon, colours, theme, app name
app/build.gradle.kts                                        # module config (compileSdk 35, minSdk 26)
.github/workflows/android.yml                               # CI: debug APK on every PR / push
gradle/wrapper/gradle-wrapper.properties                    # Gradle 8.9 pin for Android Studio
```

The whole UI lives in one Compose file on purpose: single-activity, no navigation library, one
`AppData` state object that is serialised to SharedPreferences as JSON.

## Get a ready-to-install APK without a local Android SDK

1. Push this branch (or merge the PR) to GitHub.
2. Open **Actions → Build Android APK** — it runs on every pull request and on `main`/`master`
   (open the latest run of the branch you want; a pull request produces one automatically).
3. Open the finished run and download the **NayiShuruaat365-debug-apk** artifact.
4. Unzip it and install `app-debug.apk` on the phone (allow "install unknown apps").

Locally: `gradle assembleDebug` (or Android Studio's **Build > Build APK(s)**).
`./gradlew` is not committed, so run `gradle wrapper` once if you prefer the wrapper.

## Build requirements

- Android Studio Ladybug or newer (or a compatible recent Android Studio)
- JDK 17
- Android SDK Platform 35
- Gradle 8.9+ (Android Gradle Plugin 8.7.3 will use a compatible Gradle 8.x release)

Open this folder in Android Studio and allow Gradle sync. Then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

The APK output will be under `app/build/outputs/apk/debug/` for a debug build.

## Package details

- Application ID: `com.nayishuruaat365.app`
- Version: `1.0.0`
- Minimum Android: API 26 (Android 8.0)
- Target SDK: 35

## Data and privacy

App data is stored locally in SharedPreferences as JSON. Backup creates a JSON file chosen by the user; restore imports a previously exported JSON backup. No account or cloud service is required.

## Important scope notes

This is the first functional source-code build, not a medical device. The included health routines are general habit prompts, not diagnoses or treatment instructions. Dental decay and persistent digestive symptoms should be assessed by qualified clinicians. The app does not currently provide scheduled OS notifications, automatic screen-time monitoring, cloud sync, or encrypted backup. Those can be added in a later release.

## Build an APK with GitHub Actions (no local Android SDK needed)

The project includes `.github/workflows/android.yml`. Upload/push the project to a GitHub repository on the `main` or `master` branch, then open **Actions → Build Android APK**. You can also select **Run workflow**. When the run succeeds, download the `NayiShuruaat365-debug-apk` artifact. This produces a debug APK for testing, not a Play Store release-signed APK.
