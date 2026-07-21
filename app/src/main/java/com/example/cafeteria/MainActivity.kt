package com.example.cafeteria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cafeteria.ui.theme.CafeteriaTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CafeteriaTheme {
                MaterialTheme {
                    CoffeeShop()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoffeeShop() {

    val orden = remember {
        mutableStateListOf<String>()
    }

    val precioLatte = 60
    val precioAmericano = 50
    val precioCapuchino = 45

    val latteCantidad = orden.count { it == "Latte" }
    val americanoCantidad = orden.count { it == "Americano" }
    val capuchinoCantidad = orden.count { it == "Capuchino" }

    val total = orden.sumOf {
        when (it) {
            "Latte" -> precioLatte
            "Americano" -> precioAmericano
            "Capuchino" -> precioCapuchino
            else -> 0
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Tu Orden")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Elige tu café",
                style = MaterialTheme.typography.headlineSmall
            )

            Card {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {
                        Text(
                            text = "Latte",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Precio: $$precioLatte"
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Latte")) {
                                    orden.remove("Latte")
                                }
                            }
                        ) {
                            Text("-")
                        }

                        Text(
                            text = "$latteCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )

                        FilledIconButton(
                            onClick = {
                                orden.add("Latte")
                            }
                        ) {
                            Text("+")
                        }

                    }
                }
            }
            Card {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {
                        Text(
                            text = "Americano",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Precio: $$precioAmericano"
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Americano")) {
                                    orden.remove("Americano")
                                }
                            }
                        ) {
                            Text("-")
                        }

                        Text(
                            text = "$americanoCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )

                        FilledIconButton(
                            onClick = {
                                orden.add("Americano")
                            }
                        ) {
                            Text("+")
                        }

                    }
                }
            }

            Card {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {
                        Text(
                            text = "Capuchino",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Precio: $$precioCapuchino"
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Capuchino")) {
                                    orden.remove("Capuchino")
                                }
                            }
                        ) {
                            Text("-")
                        }

                        Text(
                            text = "$capuchinoCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )

                        FilledIconButton(
                            onClick = {
                                orden.add("Capuchino")
                            }
                        ) {
                            Text("+")
                        }

                    }
                }
            }
            HorizontalDivider()

            Text(
                text = "Resumen de orden",
                style = MaterialTheme.typography.titleLarge
            )

            if (latteCantidad > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Latte",
                        modifier = Modifier.weight(.1f)
                    )
                    Text(
                        text = "x $latteCantidad",
                        modifier = Modifier.weight(.3f)

                    )
                    Text(
                        "$${"%.2f".format((latteCantidad * precioLatte).toDouble())}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            }
            if (americanoCantidad > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Americano",
                        modifier = Modifier.weight(.1f)
                    )

                    Text(
                        text = "x $americanoCantidad",
                        modifier = Modifier.weight(.3f)
                    )

                    Text(
                        "$${"%.2f".format((americanoCantidad * precioAmericano).toDouble())}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            }

            if (capuchinoCantidad > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Capuchino",
                        modifier = Modifier.weight(.1f)
                    )

                    Text(
                        text = "x $capuchinoCantidad",
                        modifier = Modifier.weight(.3f)
                    )

                    Text(
                        "$${"%.2f".format((capuchinoCantidad * precioCapuchino).toDouble())}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            }
            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Artículos",
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${orden.size}",

                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "total" ,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$${"%.2f".format(total.toDouble())}",
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    orden.clear()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = orden.isNotEmpty()
            ) {
                Text(
                    text = "Enviar Orden"
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun CoffeeShopPreview() {
    CafeteriaTheme {
        CoffeeShop()
    }
}
