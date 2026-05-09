package com.example.partial2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AñadirYMostrar(prod: Inventario){
    var id by remember{ mutableStateOf("") }
    var nombre by remember{ mutableStateOf("") }
    var categoría by remember{ mutableStateOf("") }
    var precio_venta by remember{ mutableStateOf("") }
    var precioCoste by remember{ mutableStateOf("") }
    var stockA by remember{ mutableStateOf("") }
    var stockM by remember{ mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text(text = " ID del producto") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text(text = "nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = precio_venta,
            onValueChange = { precio_venta = it },
            label = { Text(text = "precio de venta") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = categoría,
            onValueChange = { categoría = it },
            label = { Text(text = "precio de venta") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = stockA,
            onValueChange = { stockA = it },
            label = { Text(text = "stock Actual") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = stockM,
            onValueChange = { stockM = it },
            label = { Text(text = "La alerta") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                    if (id.isEmpty()){
                        //simplemente no hace nadota
                    }else{

                        val alert= if(stockA<=stockM){"PELIGRO"}else{"THIS IS FINE"} //COMO EL CHUCHO DEL MEME
                        val nombreDesco= if (nombre.isEmpty()){"Desconocido"}else{nombre.toString()}
                        val preciov= precio_venta.toDoubleOrNull()?: 0.0
                        val precioc= precioCoste.toDoubleOrNull()?: 0.0
                        val stocka= stockA.toIntOrNull()?: 0
                        val stockm= stockM.toIntOrNull()?: 0
                        val ProdNuev= Producto(id, nombreDesco, categoría, preciov,
                            precioc, stocka, stockm, alert)
                        prod.AgregarNProducto(ProdNuev)
                    }

            }
        ){
            Text(text= "Añadir producto al invent")
        }
        Button(
            onClick = {
                val preciov= precio_venta.toDoubleOrNull()?: 0.0
                prod.CambiarPrecioVenta(id, preciov)//solo se miran las modificaciones al agregar un nuevo dato por algún motivo
            }
        ){
            Text("Modificar el precio de venta")
        }
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp)
        ){
            items(items= prod.listaProductos, key= {it.id}){
                    produ -> Listado(produ, onDelete = {prod.QuitarProducto(produ)})
        }
    }
}
}
@Composable
fun Listado(prod: Producto, onDelete:()-> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding().fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("INFORMACIÓN ")
                Text("Id:")
                Text("Nombre del producto:")
                Text("Categoría")
                Text("Precio")
                Text("Coste")
                Text("Stock actual")
                Text("Stock Mínimo")
                Text("Peligro Stock bajo?")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("")
                Text("${prod.id}")
                Text("${prod.nombre}")
                Text("${prod.categoría}:")
                Text("${prod.precio_venta}")
                Text("${prod.precio_coste_og}")
                Text("${prod.stock_actual}")
                Text("${prod.stock_alert}")
                Text("${prod.alerta}")
            }
            IconButton(onClick = onDelete) {//conectá esto en el lazy column
                Icon(
                    imageVector = Icons.Default.Delete, contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
