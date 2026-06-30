package com.kheang.sunnyweather.data.remote

import com.kheang.sunnyweather.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("current") current: String,
        @Query("hourly") hourly: String
    ): WeatherResponse
}