package com.ricardocervezasapp.models

import com.google.gson.annotations.SerializedName

data class Beer(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("price") val price: String,
    @SerializedName("image") val image: String
)