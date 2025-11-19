package uta.edu.ec.examen.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaVectorIndices(original: IntArray, indices: IntArray, alSiguiente: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Vector original")
        Text(text = unirArregloEnteros(original))
        Text(text = "Vector de índices (ordenados de menor a mayor)")
        Text(text = unirArregloEnteros(indices))
        Button(onClick = alSiguiente, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Siguiente")
        }
    }
}

private fun unirArregloEnteros(arreglo: IntArray): String {
    val sb = StringBuilder()
    var i = 0
    if (arreglo.size > 0) {
        do {
            sb.append(arreglo[i])
            if (i != arreglo.size - 1) sb.append(' ')
            i++
        } while (i < arreglo.size)
    }
    return sb.toString()
}
