package com.example.realtimeweather.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("/v1/forecast.json")
    suspend fun getWeather(
        @Query("key") apikey: String,
        @Query("q") city: String,
        @Query("days") days: Int = 3
    ): Response<WeatherModel>
}