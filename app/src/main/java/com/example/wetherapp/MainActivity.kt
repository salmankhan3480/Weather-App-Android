package com.example.wetherapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val citytext = findViewById<TextView>(R.id.cityText)
        val temtext = findViewById<TextView>(R.id.tempText)
        val weathertext = findViewById<TextView>(R.id.weatherText)
        val humidityext = findViewById<TextView>(R.id.humidityText)
        val intercity = findViewById<EditText>(R.id.cityEditText)
        val button = findViewById<Button>(R.id.searchButton)

        val retrofitBuilder = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Api_interface::class.java)

        button.setOnClickListener {

            val cityname = intercity.text.toString()
            if (cityname.isEmpty()) {
                temtext.text = "Plase Inter your city Name"
            } else {

                val retrofitdata = retrofitBuilder.getWether(
                    cityname,
                    "11f53cd929ca0f706898f277682924eb",
                    "metric"
                )
                retrofitdata.enqueue(object : Callback<Mydata> {
                    override fun onResponse(
                        call: Call<Mydata?>,
                        response: Response<Mydata?>
                    ) {

                        if (response.isSuccessful) {
                            val data = response.body()

                            citytext.text = data?.name
                            temtext.text = "Temperature: ${data?.main?.temp} °C"
                            weathertext.text = "Weather: ${data?.weather?.get(0)?.description}"
                            humidityext.text = "Humidity: ${data?.main?.humidity}%"
                        }
                    }
                    override fun onFailure(
                        call: Call<Mydata?>,
                        t: Throwable
                    ) {
                        TODO("Not yet implemented")
                    }


                })


            }

        }

    }
}