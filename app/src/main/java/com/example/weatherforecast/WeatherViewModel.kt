
package com.example.weatherforecast

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    val weatherData = mutableStateOf<WeatherData?>(null)
    val errorMessage = mutableStateOf<String?>(null)

    fun fetchWeatherData(city: String, apiKey: String) {
        viewModelScope.launch {
            try {
                weatherData.value = RetrofitInstance.api.getWeatherData(city, apiKey)
                errorMessage.value = null
            } catch (e: Exception) {
                Log.e("WeatherViewModel", "Error fetching weather data", e)
                errorMessage.value = e.message
            }
        }
    }
}
