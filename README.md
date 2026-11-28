# Real-Time Weather App

A weather application for Android built with **Kotlin** and **Jetpack Compose**. It provides current weather conditions and forecasts for searched cities.

## Features

- Current weather information
- Hourly forecasts and a 3-day weather forecast
- City search with recent search history
- Temperature display in Celsius or Fahrenheit
- Customizable background images
- Additional weather details, including humidity, wind speed and UV index

## Screenshots

### Current Weather

<p align="center">
  <img src="screenshot/21.png" width="220" />
  <img src="screenshot/27.png" width="220" />
  <img src="screenshot/26.png" width="220" />
</p>
<p align="center">
  <img src="screenshot/22.png" width="220" />
  <img src="screenshot/28.png" width="220" />
  <img src="screenshot/29.png" width="220" />
</p>

### Hourly and Daily Forecast

<p align="center">
  <img src="screenshot/23.png" width="220" />
  <img src="screenshot/24.png" width="220" />
  <img src="screenshot/25.png" width="220" />
</p>

### Recent City Search

<p align="center">
  <img src="screenshot/30.png" width="220" />
</p>

## Technologies

- **Kotlin** – programming language
- **Jetpack Compose** and **Material 3** – user interface
- **Retrofit** and **Gson** – API communication
- **ViewModel** and **LiveData** – application data management
- **Coil** – image loading
- **DataStore Preferences** – storing recent city searches

## Setup

1. Clone the repository.
2. Open the project in IntelliJ IDEA or Android Studio.
3. Obtain an API key from [WeatherAPI.com](https://www.weatherapi.com/).
4. Add the following line to the root `local.properties` file:

   ```properties
   WEATHER_API_KEY=your_api_key
   ```

5. Synchronize Gradle and run the application on an Android device or emulator.

## Requirements

- Android SDK 31 or higher

## License

This project was created for educational purposes.