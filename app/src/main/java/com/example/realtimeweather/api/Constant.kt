package com.example.realtimeweather.api

import android.content.Context
import com.example.realtimeweather.R

object Constant {

    fun getApiKey(context: Context): String {
        return context.getString(R.string.weather_api_key)
    }
}