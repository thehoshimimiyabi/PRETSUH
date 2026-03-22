package com.example.pretsuh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pretsuh.ui.theme.PRETSUHTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PRETSUHTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf("game") }

    if (currentScreen == "game") {
        GameScreen(onGoToCredits = { currentScreen = "credits" })
    } else {
        CreditScreen(onBack = { currentScreen = "game" })
    }
}

@Composable
fun GameScreen(onGoToCredits: () -> Unit) {
    var pretzels by remember { mutableStateOf(0) }
    var upgradeLevel by remember { mutableStateOf(1) }
    var upgradeCost by remember { mutableStateOf(10) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {

        Text("preh", fontSize = 28.sp)

        Text("Pretzels: $pretzels", fontSize = 22.sp)

        Button(
            onClick = { pretzels += upgradeLevel },
            modifier = Modifier.size(150.dp)
        ) {
            Text("🥨", fontSize = 40.sp)
        }

        Button(
            onClick = {
                if (pretzels >= upgradeCost) {
                    pretzels -= upgradeCost
                    upgradeLevel++
                    upgradeCost += 10
                } else {
                    message = "Not enough pretzels!"
                    kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch {
                        kotlinx.coroutines.delay(2000)
                        message = ""
                    }
                }
            }
        ) {
            Text("add like one more pretzel per click \nCost: $upgradeCost")
        }

        if (message.isNotEmpty()) {
            Text(message, fontSize = 16.sp)
        }

        Button(onClick = onGoToCredits) {
            Text("Credits")
        }
    }
}

@Composable
fun CreditScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("credih", fontSize = 28.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text("Created by:")
        Text("rayson")
        Text("debugged by chatgpt (IM SORRY PLEASE DONT KILL ME PLEASE I WAS DESPERATE OPTION ENTER DIDNT GIVE ME MY ANSWERS IM SORRY)")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onBack) {
            Text("Back")
        }
    }
}