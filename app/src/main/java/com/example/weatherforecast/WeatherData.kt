
package com.example.weatherforecast

import com.google.gson.annotations.SerializedName

data class WeatherData(
    @SerializedName("main") val main: Main,
    @SerializedName("weather") val weather: List<Weather>,
    @SerializedName("name") val name: String
)

data class Main(
    @SerializedName("temp") val temp: Double
)

data class Weather(
    @SerializedName("main") val main: String,
    @SerializedName("description") val description: String
)
