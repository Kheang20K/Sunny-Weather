package com.kheang.sunnyweather.ui

import android.app.Activity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class MyPagerAdapter(
    activity: FragmentActivity
): FragmentStateAdapter(activity) {

    private val tabs = listOf("Home","Card","QR","More")
    override fun createFragment(position: Int): Fragment {
        return PageFragment.newInstance(tabs[position])
    }

    override fun getItemCount(): Int {
        return tabs.size
    }
}