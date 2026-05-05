package com.ricardocervezasapp.api

import com.ricardocervezasapp.models.Beer
import retrofit2.Call
import retrofit2.http.GET

interface BeerApiService {
    @GET("beers/ale")
    fun getAleBeers(): Call<List<Beer>>
}