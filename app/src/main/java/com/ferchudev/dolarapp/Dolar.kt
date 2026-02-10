package com.ferchudev.dolarapp

import com.google.gson.annotations.SerializedName

data class Dolar(
    val moneda: String,
    val casa: String,
    val nombre: String,
    val compra: Double,
    val venta: Double,
    @SerializedName("fechaActualizacion") val fechaActualizacion: String
)
