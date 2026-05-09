package com.example.partial2

import androidx.compose.runtime.mutableStateListOf

class Inventario {

    val listaProductos= mutableStateListOf<Producto>()
    fun AgregarNProducto(varRef: Producto){
        listaProductos.add(varRef)
    }
    fun QuitarProducto(varRef: Producto){
        listaProductos.remove(varRef)
    }
    fun CambiarPrecioVenta(varRef: String, Nuevodato: Double){
        listaProductos.find{it.id.equals(varRef)}?.precio_venta= Nuevodato
    }
    fun CambiarPrecioCoste(varRef: String, Nuevodato: Double){
        listaProductos.find{it.id.equals(varRef)}?.precio_coste_og= Nuevodato // ya no dió tiempo
    }

    //La advertencia y el mostrar datos será en la pantalla
}