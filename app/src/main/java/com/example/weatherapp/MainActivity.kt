package com.example.weatherapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val cityEditText = findViewById<EditText>(R.id.cityEditText)
        val searchButton = findViewById<Button>(R.id.searchButton)

        val recentCard = findViewById<LinearLayout>(R.id.recentCard)
        val popularCard = findViewById<LinearLayout>(R.id.popularCard)

        searchButton.setOnClickListener {

            val city = cityEditText.text.toString().trim()

            if (city.isNotEmpty()) {

                val intent = Intent(
                    this,
                    WeatherDetailActivity::class.java
                )

                intent.putExtra("CITY_NAME", city)

                startActivity(intent)

            } else {

                cityEditText.error = "Please enter a city"

            }
        }

        recentCard.setOnClickListener {

            openWeather("London")

        }

        popularCard.setOnClickListener {

            openWeather("Tokyo")

        }
    }

    private fun openWeather(city: String) {

        val intent = Intent(
            this,
            WeatherDetailActivity::class.java
        )

        intent.putExtra("CITY_NAME", city)

        startActivity(intent)
    }
}