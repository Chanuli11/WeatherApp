package com.example.weatherapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WeatherDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather_detail)

        val cityName = intent.getStringExtra("CITY_NAME") ?: "Unknown"
        
        val cityNameTextView = findViewById<TextView>(R.id.cityNameTextView)
        cityNameTextView.text = cityName
        
        val backButton = findViewById<TextView>(R.id.backButton)
        backButton.setOnClickListener {
            finish()
        }
        
        val topSearchButton = findViewById<TextView>(R.id.topSearchButton)
        topSearchButton.setOnClickListener {
            finish() // Just go back to search for now
        }
    }
}
