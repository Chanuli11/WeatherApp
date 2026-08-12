package com.example.weatherapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val apiKey = "f96e4194ee135bce58d0eb60684bf1c4"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCity = findViewById<android.widget.EditText>(R.id.etCity)
        val btnSearch = findViewById<android.widget.Button>(R.id.btnSearch)
        val tvResult = findViewById<android.widget.TextView>(R.id.tvResult)

        btnSearch.setOnClickListener {
            val city = etCity.text.toString().trim()

            // Case 1: empty city name
            if (city.isEmpty()) {
                Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            tvResult.text = "Loading..."

            RetrofitClient.instance.getWeather(city, apiKey)
                .enqueue(object : Callback<WeatherResponse> {
                    override fun onResponse(
                        call: Call<WeatherResponse>,
                        response: Response<WeatherResponse>
                    ) {
                        if (response.isSuccessful && response.body() != null) {
                            val data = response.body()!!
                            tvResult.text = """
                                ${data.name}
                                ${data.main.temp}°C
                                ${data.weather[0].description}
                                Humidity: ${data.main.humidity}%
                                Wind Speed: ${data.wind.speed} km/h
                            """.trimIndent()
                        } else if (response.code() == 404) {
                            // Case 2: invalid city
                            tvResult.text = "City not found. Please check the spelling."
                        } else {
                            // Case 4: other API error
                            tvResult.text = "Something went wrong (code ${response.code()})."
                        }
                    }

                    override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                        // Case 3: network error
                        tvResult.text = "Network error. Check your internet connection."
                    }
                })
        }
    }
}