package com.example.gasolinaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gasolinaapp.ui.theme.GasolinaAppTheme
import java.text.NumberFormat



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GasolinaAppTheme{

                // Contenedor principal con color del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CostGasLayout()
                }
            }
        }
    }
}

// ================= DISEÑO PRINCIPAL =================

@Composable
fun CostGasLayout() {

    // --------- ESTADOS ---------
    var precio by remember { mutableStateOf("") }
    var litros by remember { mutableStateOf("") }
    var propina by remember { mutableStateOf("") }
    var incluirPropina by remember { mutableStateOf(false) }
    var total by remember { mutableStateOf("") }

    // --------- COLUMNA CENTRADA ---------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFECECEC)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // --------- TÍTULO ---------
                Text(
                    text = "Calcular Monto de Gasolina",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                // --------- PRECIO POR LITRO ---------
                CampoNumero(
                    label = "Precio por litro",
                    icono = R.drawable.ic_money,
                    value = precio,
                    imeAction = ImeAction.Next
                ) {
                    if (it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        precio = it
                    }
                }

                // --------- LITROS ---------
                CampoNumero(
                    label = "Cantidad de litros",
                    icono = R.drawable.ic_gas,
                    value = litros,
                    imeAction = ImeAction.Next
                ) {
                    if (it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        litros = it
                    }
                }

                // --------- PROPINA ---------
                CampoNumero(
                    label = "Propina",
                    icono = R.drawable.ic_tip,
                    value = propina,
                    imeAction = ImeAction.Done,
                    enabled = incluirPropina
                ) {
                    if (it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        propina = it
                    }
                }

                // --------- SWITCH ---------
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Agregar propina")
                    Spacer(modifier = Modifier.width(10.dp))
                    Switch(
                        checked = incluirPropina,
                        onCheckedChange = { incluirPropina = it }
                    )
                }

                // --------- BOTÓN CALCULAR ---------
                Button(
                    onClick = {

                        val precioDouble = precio.toDoubleOrNull() ?: 0.0
                        val litrosDouble = litros.toDoubleOrNull() ?: 0.0
                        val propinaDouble = propina.toDoubleOrNull() ?: 0.0

                        val subtotal = precioDouble * litrosDouble

                        val resultado = if (incluirPropina) {
                            subtotal + propinaDouble
                        } else {
                            subtotal
                        }

                        total = NumberFormat.getCurrencyInstance().format(resultado)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Calcular")
                }

                // --------- TOTAL (NO EDITABLE) ---------
                Text(
                    text = "Monto Total: $total",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ================= CAMPO REUTILIZABLE =================

@Composable
fun CampoNumero(
    label: String,
    @DrawableRes icono: Int,
    value: String,
    imeAction: ImeAction,
    enabled: Boolean = true,
    onValueChange: (String) -> Unit
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                painter = painterResource(id = icono),
                contentDescription = null
            )
        },
        singleLine = true,
        enabled = enabled,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal,
            imeAction = imeAction
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
fun CostGasLayoutPreview() {
    GasolinaAppTheme {
        CostGasLayout()
    }
}
