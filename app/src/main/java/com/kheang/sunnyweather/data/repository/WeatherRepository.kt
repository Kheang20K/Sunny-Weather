package com.kheang.sunnyweather.data.repository

import com.kheang.sunnyweather.data.model.WeatherResponse
import com.kheang.sunnyweather.data.remote.ApiService
import java.lang.Exception

class WeatherRepository(
    private val api : ApiService
) {
    suspend fun getWeathers(): Result<WeatherResponse>{
        return try {
            Result.success(
                api.getWeather(
                    lat = 11.5625,
                    lon = 104.9160,
                    current = "temperature_2m,wind_speed_10m",
                    hourly = "temperature_2m,relative_humidity_2m,wind_speed_10m"
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }

    }
}