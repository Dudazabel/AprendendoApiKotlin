package com.example.aprendendoapi.network

import com.example.aprendendoapi.data.Pais
import retrofit2.http.GET

interface PaisApiService {

    @GET("v3.1/all")
    suspend fun getCountries(): List<Pais>

}