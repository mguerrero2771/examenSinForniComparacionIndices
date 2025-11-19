package uta.edu.ec.examen.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaEntrada(
    textoN: String,
    alCambiarN: (String) -> Unit,
    textosValores: List<String>,
    alCambiarValor: (Int, String) -> Unit,
    alSiguiente: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Tamaño del vector (n)")
        OutlinedTextField(
            value = textoN,
            onValueChange = alCambiarN,
            modifier = Modifier.fillMaxWidth(),
        )
        if (textosValores.isNotEmpty()) {
            Text(text = "Datos de entrada")
            LazyColumn(modifier = Modifier.weight(1f, fill = true)) {
                itemsIndexed(textosValores) { index, txt ->
                    androidx.compose.foundation.layout.Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "[$index]")
                        OutlinedTextField(
                            value = txt,
                            onValueChange = { alCambiarValor(index, it) },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
        Button(
            onClick = alSiguiente,
            modifier = Modifier.fillMaxWidth(),
            enabled = esEntradaValida(textoN, textosValores)
        ) {
            Text(text = "Siguiente")
        }
    }
}

private fun esEntradaValida(textoN: String, valores: List<String>): Boolean {
    val n = textoN.toIntOrNull() ?: return false
    if (n < 0) return false
    if (valores.size != n) return false
    var i = 0
    while (i < n) {
        if (valores[i].toIntOrNull() == null) return false
        i++
    }
    return true
}
