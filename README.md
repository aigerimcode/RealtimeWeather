Real-Time Weather App

A weather application for Android built with Kotlin and Jetpack Compose. It provides current weather conditions and forecasts for searched cities.

Features

The app displays current weather information, hourly forecasts and a 3-day weather forecast. Users can search for cities and access their recent search history.

Temperature can be displayed in Celsius or Fahrenheit. The interface also includes customizable background images and additional weather details such as humidity, wind speed and UV index.



Current Weather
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
Hourly and Daily Forecast
<p align="center">
  <img src="screenshot/23.png" width="220" />
  <img src="screenshot/24.png" width="220" />
  <img src="screenshot/25.png" width="220" />
</p>

Recent city search
<p align="center">
  <img src="screenshot/30.png" width="220" />
</p>

Technologies

The application is developed using Kotlin and Jetpack Compose with Material 3 for the user interface. Retrofit and Gson handle communication with the WeatherAPI.com service.
ViewModel and LiveData are used for managing application data, Coil handles image loading, and DataStore Preferences stores recent city searches.

Setup

To run the application, clone the repository and open the project in IntelliJ IDEA or Android Studio.

An API key from WeatherAPI.com is required. Add it to the root local.properties file:

WEATHER_API_KEY = your_api_key

After synchronizing Gradle, the application can be built and run on an Android device or emulator.

Requirements

Android SDK 31 or higher.

License

This project was created for educational purposes.