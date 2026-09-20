package com.example.winratecalculator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize()
            ) {
                WebViewScreen()
            }
        }
    }
}

@Composable
fun WebViewScreen() {

    var total by remember { mutableStateOf("") }
    var wr by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("-") }
    var funText by remember { mutableStateOf("") }

    val context = LocalContext.current

    fun calculate() {
        val t = total.toIntOrNull()
        val w = wr.toDoubleOrNull()
        val targetWR = target.toDoubleOrNull()

        if (t == null || t <= 0) {
            result = "Masukin total match dulu"
            funText = ""
            return
        }

        if (w == null || w <= 0 || w >= 100) {
            result = "Masukin WR valid"
            funText = ""
            return
        }

        val win = ((w / 100) * t).toInt()
        val lose = t - win

        // 🔥 BOX 1 (hasil utama)
        result = "Win: $win | Lose: $lose"

        // 🔥 BOX 2 (estimasi, bukan sarkas lagi)
        if (targetWR != null && targetWR > 0 && targetWR < 100) {

            val needed = ((targetWR / 100 * t - win) / (1 - targetWR / 100))

            if (needed <= 0) {
                funText = "WR lu udah nyampe target 😌"
            } else {
                funText = "Butuh ${needed.toInt()} win tanpa kalah buat ke ${targetWR}%"
            }

        } else {
            funText = "Masukin target WR dulu"
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(20.dp)
                .background(
                    Color(0x99000000),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Winrate Checker", color = Color.White)

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = total,
                onValueChange = {
                    total = it
                    calculate()
                },
                label = { Text("Total Match") },
                colors = textFieldColors()
            )

            OutlinedTextField(
                value = wr,
                onValueChange = {
                    wr = it
                    calculate()
                },
                label = { Text("WR") },
                colors = textFieldColors()
            )

            OutlinedTextField(
                value = target,
                onValueChange = {
                    target = it
                    calculate()
                },
                label = { Text("Target WR") },
                colors = textFieldColors()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x22FFFFFF), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Text(result, color = Color.White)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x11FFFFFF), RoundedCornerShape(12.dp))
                    .padding(10.dp)
            ) {
                Text(funText, color = Color.LightGray)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    try {
                        val intent = Intent(Intent.ACTION_MAIN).apply {
                            addCategory(Intent.CATEGORY_LAUNCHER)
                            setPackage("com.mobile.legends")
                        }

                        context.startActivity(intent)
                    } catch (e: Exception) {
                        // fallback ke Play Store
                        val playStoreIntent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://play.google.com/store/apps/details?id=com.mobile.legends")
                        )
                        context.startActivity(playStoreIntent)
                    }
                }
            ) {
                Text("Open Mobile Legends")
            }
        }
    }
}

@Composable
fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,

    focusedLabelColor = Color.White,
    unfocusedLabelColor = Color.LightGray,

    cursorColor = Color.White,

    focusedBorderColor = Color.White,
    unfocusedBorderColor = Color.Gray
)
