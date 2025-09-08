package com.kaquenduri.myapplication1


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.ui.Alignment

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Email

import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                InterfazSimple()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun InterfazSimple() {
    // Estado para el Snackbar
    val estadoSnackbar = remember { SnackbarHostState() }
    val alcanceCorrutina = rememberCoroutineScope()

    // Estado del slider
    var valorDificultad by remember { mutableStateOf(0.5f) }

    // Estado de chip seleccionado
    var categoriaSeleccionada by remember { mutableStateOf("Secundaria") }

    // Estado para mostrar el diálogo
    var mostrarDialogo by remember { mutableStateOf(false) }

    // Estado del Pager
    val estadoPaginas = rememberPagerState(pageCount = { 2 })

    Scaffold(snackbarHost = { SnackbarHost(estadoSnackbar) }) { padding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 1. Chip
                AssistChip(
                    onClick = {
                        categoriaSeleccionada = if (categoriaSeleccionada == "Secundaria")
                            "Primaria"
                        else
                            "Secundaria"
                    },
                    label = { Text("Categoría: $categoriaSeleccionada") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 2. Paginas simples
                HorizontalPager(
                    state = estadoPaginas,
                    modifier = Modifier.height(100.dp)
                ) { pagina ->
                    Text(
                        text = if (pagina == 0) "Página 1" else "Página 2",
                        modifier = Modifier
                            .fillMaxSize()
                            .wrapContentSize(Alignment.Center)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 3. Tarjeta con icono
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Cyan),
                    onClick = { mostrarDialogo = true }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Icono de Curso",
                            tint = Color.Blue
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Curso de Móviles")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4. Slider
                Text("Dificultad: ${(valorDificultad * 100).toInt()}%")
                Slider(
                    value = valorDificultad,
                    onValueChange = { valorDificultad = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 5. Grid de botones
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.height(150.dp),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(4) { indice ->
                        Button(
                            onClick = { /* Acción botón */ },
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Text("Botón ${indice + 1}")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 6. Tooltip con Icono
                val estadoTooltip = rememberTooltipState()
                TooltipBox(
                    state = estadoTooltip,
                    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                    tooltip = {
                        PlainTooltip { Text("Más información aquí") }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Info",
                        tint = Color.Blue
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 7. Botón que muestra Snackbar
                Button(onClick = {
                    alcanceCorrutina.launch {
                        estadoSnackbar.showSnackbar("Te inscribiste en $categoriaSeleccionada")
                    }
                }) {
                    Text("Inscribirme")
                }
            }
        }
    }

    // 8. Diálogo
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Confirmar inscripción") },
            text = { Text("¿Quieres inscribirte en $categoriaSeleccionada?") },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("Sí")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("No")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaInterfaz() {
    InterfazSimple()
}
