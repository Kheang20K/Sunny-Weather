package com.kheang.sunnyweather

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.tabs.TabLayoutMediator
import com.kheang.sunnyweather.data.remote.RetrofitInstance
import com.kheang.sunnyweather.data.repository.WeatherRepository
import com.kheang.sunnyweather.databinding.ActivityMainBinding
import com.kheang.sunnyweather.ui.MyPagerAdapter
import com.kheang.sunnyweather.viewmodel.WeatherViewModel
import com.kheang.sunnyweather.viewmodel.WeatherViewModelFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private lateinit var mAdapterPager : MyPagerAdapter
    private val viewModel: WeatherViewModel by viewModels {
        WeatherViewModelFactory(
            WeatherRepository(
                RetrofitInstance.api
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.getWeather()
//        observeData()

        initTab()
    }

    private fun initTab() {
        mAdapterPager = MyPagerAdapter(this)
        binding.viewPager.adapter = mAdapterPager
        val titles = listOf(
            "Home",
            "Card",
            "QR",
            "More"
        )
        TabLayoutMediator(
            binding.tabLayout,
            binding.viewPager
        ) { tab, position ->
            tab.text = titles[position]
        }.attach()

    }

//    @SuppressLint("SetTextI18n")
//    private fun observeData() {
//        viewModel.weather.observe(this){weatherResponse ->
//            binding.txtTemperature.text = "${weatherResponse.current.temperature_2m} °C"
//
//            binding.txtWindSpeed.text = "${weatherResponse.current.wind_speed_10m} km/h"
//        }
//        viewModel.error.observe(this){message ->
//
//            Toast.makeText(
//                this,
//                message,
//                Toast.LENGTH_SHORT
//            ).show()
//
//        }
//
//    }

}