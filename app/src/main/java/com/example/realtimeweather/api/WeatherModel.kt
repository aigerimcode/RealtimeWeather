package com.example.realtimeweather.api

data class WeatherModel(
    val current: Current,
    val location: Location,
    val forecast: Forecast
)

data class Forecast(
    val forecastday: List<ForecastDay>
)

data class ForecastDay(
    val date: String,
    val day: Day,
    val hour: List<Hour>
)

data class Day(
    val maxtemp_c: Float,
    val mintemp_c: Float,
    val maxtemp_f: Float,
    val mintemp_f: Float,
    val condition: Condition
)

data class Hour(
    val time: String,
    val temp_c: Float,
    val temp_f: Float,
    val condition: Condition,
    val chance_of_rain: Int,
    val wind_kph: Float,
    val wind_dir: String
)

