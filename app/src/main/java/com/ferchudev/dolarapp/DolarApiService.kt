package com.ferchudev.dolarapp

import retrofit2.http.GET

interface DolarApiService {
    @GET("v1/dolares")
    suspend fun getDolares(): List<Dolar>
}
