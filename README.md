<div align="center">

# 🌤️ Weather App

**A modern Android weather UI that shows today's conditions, an hourly forecast, and a 7-day outlook, built with Java and Material Design 3.**

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-29-blue)
![Target SDK](https://img.shields.io/badge/Target%20SDK-34-blue)
![UI](https://img.shields.io/badge/UI-Material%20Design%203-757575?logo=materialdesign&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

</div>

---

## 📖 Overview

**Weather App** is an Android application with a clean, gradient-styled interface for viewing weather information at a glance. The home screen presents the current temperature, high/low values, rain chance, wind speed, and humidity, together with a horizontally scrolling **hourly forecast**. A second screen lists the **next 7 days** with their conditions and temperature ranges.

> ℹ️ The current version uses **sample (static) data** defined in the code to demonstrate the UI and architecture. Connecting it to a live weather API is part of the [Roadmap](#️-roadmap).

## ✨ Features

- 🌡️ **Current weather summary**: temperature, high / low, date and time
- 💧 **Key metrics**: rain probability, wind speed, and humidity
- ⏱️ **Hourly forecast**: horizontal `RecyclerView` of cards with icon and temperature
- 📅 **7-day forecast**: vertical list with day, icon, condition, and high / low temperatures
- 🖼️ **Weather icons** for sunny, cloudy, partly cloudy, rainy, stormy, windy, and snowy conditions
- 🎨 **Custom gradient backgrounds** and rounded cards
- 📱 **Edge-to-edge** layout that respects system bars
- 🌗 **Material 3 DayNight** theme with a dedicated night resource set

## 📱 Screenshots

> Add your screenshots to a `screenshots/` folder and update the paths below.

| Home | Next 7 Days |
|:----:|:-----------:|
| ![Home](screenshots/home.png) | ![Forecast](screenshots/forecast.png) |

## 🛠️ Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java 11 |
| Platform | Android SDK (compileSdk 36) |
| UI | Material Components (Material 3), ConstraintLayout, CardView |
| Lists | RecyclerView (horizontal & vertical) |
| Image loading | [Glide 4.15.1](https://github.com/bumptech/glide) |
| Build system | Gradle (Kotlin DSL) with version catalog |
| Testing | JUnit, AndroidX Test |

## 🏗️ Architecture

The project uses a simple, layered package structure. The diagram below shows how the screens, adapters, models, and resources relate to each other:

![Architecture Diagram](docs/architecture.png)

### Navigation Flow

![Navigation Flow](docs/navigation.png)

### How it works

1. `MainActivity` builds a list of `Hourly` objects and displays them in a horizontal `RecyclerView` through `HourlyAdapters`.
2. Tapping the **Next 7 Days** label opens `FutuerActivity`.
3. `FutuerActivity` builds a list of `FutureDomain` objects and shows them in a vertical `RecyclerView` through `FutureAdapters`.
4. Each adapter resolves the weather icon by name from the `drawable` resources and loads it with Glide.

## 📂 Project Structure

```
WeatherApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/finalproject/
│   │   │   │   ├── Activity/
│   │   │   │   │   ├── MainActivity.java        # Home screen (today + hourly)
│   │   │   │   │   └── FutuerActivity.java      # 7-day forecast screen
│   │   │   │   ├── Adapters/
│   │   │   │   │   ├── HourlyAdapters.java      # Hourly RecyclerView adapter
│   │   │   │   │   └── FutureAdapters.java      # Daily RecyclerView adapter
│   │   │   │   └── Domains/
│   │   │   │       ├── Hourly.java              # Hourly forecast model
│   │   │   │       └── FutureDomain.java        # Daily forecast model
│   │   │   ├── res/
│   │   │   │   ├── drawable/                    # Gradient backgrounds, launcher layers
│   │   │   │   ├── drawable-*dpi/               # Weather icons (sunny, cloudy, rainy, ...)
│   │   │   │   ├── layout/                      # activity_main, activity_futuer, viewholder_*
│   │   │   │   ├── mipmap-*/                    # Launcher icons
│   │   │   │   ├── values/                      # strings, colors, themes
│   │   │   │   ├── values-night/                # Dark theme
│   │   │   │   └── xml/                         # Backup & data extraction rules
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/                         # Instrumented tests
│   │   └── test/                                # Local unit tests
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   ├── wrapper/
│   └── libs.versions.toml                       # Version catalog
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat
├── LICENSE
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or newer
- An Android device or emulator running **Android 10 (API 29)** or higher

### Installation

```bash
# 1. Clone the repository
git clone https://github.com/DuniaAlleddawi/WeatherApp.git

# 2. Open the project in Android Studio
#    File → Open → select the WeatherApp folder

# 3. Let Gradle sync, then run the app
#    Run ▶ app
```

No API keys or extra configuration are required, and no internet permission is needed in the current version.

## 🧪 Testing

```bash
./gradlew test                    # Local unit tests
./gradlew connectedAndroidTest    # Instrumented tests (device/emulator required)
```

## 🗺️ Roadmap

- [ ] Fetch live data from a weather API (e.g. OpenWeatherMap or Open-Meteo)
- [ ] Detect the user's location and support city search
- [ ] Make the "Today" card dynamic (date, temperature, and conditions)
- [ ] Add pull-to-refresh and loading / error states
- [ ] Support Celsius / Fahrenheit switching
- [ ] Move hardcoded text to `strings.xml` and add Arabic localization (RTL)
- [ ] Use a `ViewModel` and `LiveData` for data handling
- [ ] Add unit and UI tests for the adapters and screens

## 🤝 Contributing

Contributions are welcome!

1. Fork the project
2. Create your feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m "Add amazing feature"`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 📄 License

Distributed under the MIT License. See [`LICENSE`](LICENSE) for more information.

## 👩‍💻 Author

**Dunia Alleddawi**

- GitHub: [@DuniaAlleddawi](https://github.com/DuniaAlleddawi)

## 🙏 Acknowledgments

- [Glide](https://github.com/bumptech/glide) for image loading
- [Material Components for Android](https://github.com/material-components/material-components-android)

---

<div align="center">

⭐ If you found this project useful, consider giving it a star!

</div>
