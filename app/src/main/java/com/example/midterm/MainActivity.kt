package com.example.midterm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var dgLiViewPager: ViewPager2
    private lateinit var dgLiTabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dgLiViewPager = findViewById(R.id.dg_li_viewPager)
        dgLiTabLayout = findViewById(R.id.dg_li_tabLayout)

        dgLiViewPager.adapter = ViewPagerAdapter(this)

        // Gogilashvili starts with consonant, so orientation must be Vertical
        dgLiViewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        TabLayoutMediator(dgLiTabLayout, dgLiViewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Input"
                1 -> "Analytics"
                else -> "Profile"
            }
        }.attach()
    }
}