package com.example.partial2

data class Producto(
    val id: String,
    val nombre: String,
    val categoría: String,
    var precio_venta: Double,
    var precio_coste_og: Double,
    var stock_actual: Int,
    var stock_alert: Int,
    var alerta: String
) {
}