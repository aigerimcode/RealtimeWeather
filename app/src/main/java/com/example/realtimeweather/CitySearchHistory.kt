package com.example.realtimeweather

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "city_search_history"
)

class CitySearchHistory(private val context: Context) {

    private val citiesKey = stringPreferencesKey("recent_cities")

    val cities: Flow<List<String>> = context.dataStore.data.map { preferences ->
        preferences[citiesKey]
            ?.split("\n")
            ?.filter { it.isNotBlank() }
            ?: emptyList()
    }

    suspend fun saveCity(city: String) {
        context.dataStore.edit { preferences ->
            val currentCities = preferences[citiesKey]
                ?.split("\n")
                ?.filter { it.isNotBlank() }
                ?: emptyList()

            val updatedCities = (listOf(city) + currentCities)
                .distinct()
                .take(5)

            preferences[citiesKey] = updatedCities.joinToString("\n")
        }
    }
}