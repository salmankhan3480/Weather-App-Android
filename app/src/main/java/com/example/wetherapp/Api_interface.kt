package com.example.wetherapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface Api_interface  {

    @GET("weather")
    fun getWether(@Query ("q") city: String,
                  @Query("appid") apikey: String,
                  @Query("units",)units: String="matric"

    ): Call<Mydata>
}