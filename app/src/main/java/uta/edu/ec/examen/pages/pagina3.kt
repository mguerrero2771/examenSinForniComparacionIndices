package uta.edu.ec.examen.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaImpresionOrdenada(original: IntArray, indices: IntArray) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Impresión del vector ordenado utilizando el vector de índices")
        val textoOrdenado = buildString {
            var i = 0
            while (i < indices.size) {
                append(original[indices[i]])
                if (i != indices.size - 1) append(" ")
                i++
            }
        }
        Text(text = textoOrdenado)
    }
}
