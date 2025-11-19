package uta.edu.ec.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.tooling.preview.Preview
import uta.edu.ec.examen.ui.theme.ExamenTheme
import uta.edu.ec.examen.pages.PantallaEntrada
import uta.edu.ec.examen.pages.PantallaImpresionOrdenada
import uta.edu.ec.examen.pages.PantallaVectorIndices

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Aplicacion(modificador = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * Muestra un texto de saludo. Útil para vistas previas.
 */
@Composable
fun Saludo(nombre: String, modificador: Modifier = Modifier) {
    Text(
        text = "Hello $nombre!",
        modifier = modificador
    )
}

@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    ExamenTheme {
        Aplicacion()
    }
}

@Composable
fun Aplicacion(modificador: Modifier = Modifier) {
    val pantalla = rememberSaveable { mutableIntStateOf(1) }
    val textoN = rememberSaveable { mutableStateOf("") }
    val textosValores = remember { mutableStateListOf<String>() }
    val valoresOriginales = remember { mutableStateOf<IntArray?>(null) }
    val vectorIndices = remember { mutableStateOf<IntArray?>(null) }

    Column(modifier = modificador.fillMaxSize().padding(16.dp)) {
        when (pantalla.intValue) {
            1 -> PantallaEntrada(
                textoN = textoN.value,
                alCambiarN = { txt ->
                    textoN.value = txt.filter { it.isDigit() }
                    val n = textoN.value.toIntOrNull() ?: 0
                    if (n >= 0) {
                        if (textosValores.size < n) {
                            var i = textosValores.size
                            while (i < n) {
                                textosValores.add("")
                                i++
                            }
                        } else if (textosValores.size > n) {
                            var i = textosValores.size - 1
                            while (i >= n) {
                                textosValores.removeAt(i)
                                i--
                            }
                        }
                    }
                },
                textosValores = textosValores,
                alCambiarValor = { idx, txt ->
                    val filtrado = if (txt.startsWith("-")) {
                        "-" + txt.drop(1).filter { it.isDigit() }
                    } else {
                        txt.filter { it.isDigit() }
                    }
                    textosValores[idx] = filtrado
                },
                alSiguiente = {
                    val n = textoN.value.toIntOrNull() ?: 0
                    val arreglo = IntArray(n)
                    var ok = true
                    var i = 0
                    while (i < n) {
                        val v = textosValores.getOrNull(i)?.toIntOrNull()
                        if (v == null) {
                            ok = false
                            break
                        } else {
                            arreglo[i] = v
                        }
                        i++
                    }
                    if (ok) {
                        valoresOriginales.value = arreglo
                        val idx = construirVectorIndices(arreglo)
                        vectorIndices.value = idx
                        pantalla.intValue = 2
                    }
                }
            )
            2 -> PantallaVectorIndices(
                original = valoresOriginales.value ?: IntArray(0),
                indices = vectorIndices.value ?: IntArray(0),
                alSiguiente = { pantalla.intValue = 3 }
            )
            3 -> PantallaImpresionOrdenada(
                original = valoresOriginales.value ?: IntArray(0),
                indices = vectorIndices.value ?: IntArray(0)
            )
        }
    }
}

/**
 * Construye y ordena un vector de índices de 0..n-1 según los valores del arreglo original, de menor a mayor.
 * Importante: NO copia ni modifica el arreglo original; solo reordena los índices.
 * Algoritmo: Bubble Sort aplicado sobre el vector de índices.
 */
private fun construirVectorIndices(valores: IntArray): IntArray {
    val n = valores.size
    val idx = IntArray(n)
    // Inicializar índices 0..n-1 usando do-while
    var i = 0
    if (n > 0) {
        do {
            idx[i] = i
            i++
        } while (i < n)
    }
    // Ordenar idx por los valores de 'valores' de menor a mayor usando do-while
    var huboIntercambios: Boolean
    do {
        huboIntercambios = false
        if (n > 1) {
            var j = 0
            do {
                val a = valores[idx[j]]
                val b = valores[idx[j + 1]]
                if (a > b) {
                    val tmp = idx[j]
                    idx[j] = idx[j + 1]
                    idx[j + 1] = tmp
                    huboIntercambios = true
                }
                j++
            } while (j < n - 1)
        }
    } while (huboIntercambios)
    return idx
}