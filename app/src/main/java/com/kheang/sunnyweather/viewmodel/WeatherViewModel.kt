package com.kheang.sunnyweather.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kheang.sunnyweather.data.model.WeatherResponse
import com.kheang.sunnyweather.data.remote.RetrofitInstance
import com.kheang.sunnyweather.data.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository
) : ViewModel(){

    private val _weather = MutableLiveData<WeatherResponse>()
    val weather: LiveData<WeatherResponse> = _weather

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun getWeather() {
        viewModelScope.launch {

            repository.getWeathers()
                .onSuccess { response ->
                    _weather.value = response
                }
                .onFailure { exception ->
                    _error.value = exception.message
                }
        }
    }


}