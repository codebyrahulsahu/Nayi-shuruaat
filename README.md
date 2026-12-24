# Nayi Shuruaat 🌱

Nayi Shuruaat ek **native Android app** hai (Kotlin + Jetpack Compose + Material 3) jo naye safar
shuru karne aur unhe roz ke chhote kadmon se continue karne me madad karta hai.

> Ye build **UI-only** hai — saara data local dummy data hai (`data/MockData.kt`). Backend, login,
> notifications aur Room/DataStore persistence abhi nahi hai; hooks uske liye already chhode gaye hain.

## Design preview

`preview/index.html` — app ke saare screens ka visual mockup (Home, Safar, Explore, Detail, Profile
dark mode, Onboarding). Browser me kholiye ya:

```bash
python3 -m http.server 8000 --directory preview
```

## Screens

| Screen | File | Kya karti hai |
|---|---|---|
| Onboarding | `ui/screens/OnboardingScreen.kt` | 3-page pager, Skip + aage badhein |
| Ghar (Home) | `ui/screens/HomeScreen.kt` | Greeting, aaj ka focus + progress ring, week strip, tasks, quote, safar preview |
| Safar list | `ui/screens/JourneysScreen.kt` | Filter chips, journey cards, FAB → template bottom sheet se naya safar |
| Explore | `ui/screens/ExploreScreen.kt` | 30-day challenge grid, tap karke safar me add |
| Safar detail | `ui/screens/JourneyDetailScreen.kt` | Milestones checklist (toggle → progress update), stats, CTA |
| Profile | `ui/screens/ProfileScreen.kt` | Stats, consistency heat grid, dark mode + reminders switches |

State ka single source of truth `ui/AppViewModel.kt` hai (in-memory); theme `ui/theme/` me hai.
Reusable composables (`ProgressRing`, `StreakPill`, `TaskRow`, `JourneyCard`, `ChallengeCard`,
`StatTile`, `PillChip`, `CheckToggle`) `ui/components/Components.kt` me hain.

## Requirements

- Android Studio Ladybug+ (AGP 8.7.3, Gradle 8.11.1 — wrapper included)
- JDK 17
- compileSdk 35, minSdk 26, targetSdk 35

## Run

```bash
# Android Studio: File → Open → is folder ko choose karein, Gradle sync, then Run ▶
# ya terminal se:
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

> Note: `gradle/wrapper/gradle-wrapper.jar` repo me include nahi hai (binary). Android Studio pehli
> baar khulte hi wrapper khud bana deta hai; ya `gradle wrapper` chala lein. Root me `gradle` /
> `./gradlew` na ho to Android Studio se hi run karein.

## Aage kya

- [ ] Room/DataStore se persistence (tasks, journeys, streak)
- [ ] WorkManager se reminders
- [ ] Login + cloud sync
- [ ] Journey create flow (custom title, emoji, duration)
- [ ] Notifications + streak freeze
