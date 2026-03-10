package com.example.loginui.composables

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.io.path.Path

@Composable
fun FirstScreen(onNavigate: () -> Unit = {}) {

    var email by remember { mutableStateOf("") }
    var password by remember {mutableStateOf("")}

    val context = LocalContext.current
    Column(Modifier
        .fillMaxSize()
        .background(Color.White), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Login", fontSize = 30.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 100.dp))
        Column(Modifier
            .padding(top = 150.dp)
            .fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Enter Email") }
            )
            OutlinedTextField(modifier = Modifier.padding(top = 7.dp),
                value = password,
                onValueChange = { password = it },
                label = { Text("Enter Password") }
            )

            Text("Password should be at least 8 characters, include 1 number, and one uppercase letter", modifier = Modifier.padding(start = 70.dp, top = 15.dp, end = 70.dp), textAlign = TextAlign.Center, color = Color.Gray, fontSize = 12.sp)

            Button( onClick = {
               if (infoCheck(context, email, password)) {
                   onNavigate()
               }
            }, shape = RoundedCornerShape(8.dp), modifier = Modifier.padding(top = 20.dp)){
                Text("Login")
            }
        }
    }
}


fun infoCheck(context: Context, email: String, password: String) : Boolean {
    val numbers = listOf(0,1,2,3,4,5,6,7,8,9)
    var includeNumber = false
    var includesCapitalLetter = false

    for (i in 0..< numbers.size){
        if (password.contains("${numbers[i]}")) {
            includeNumber = true
        }
    }

    val capitalLetters = listOf("A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z")
    for (i in 0..< capitalLetters.size) {
        if (password.contains(capitalLetters[i])) {
            includesCapitalLetter = true
        }
    }

    when {
        email.isBlank() || !email.contains("@") || !email.contains(".") -> {
            Toast.makeText(context, "Please enter a valid email", Toast.LENGTH_SHORT).show()
        }

        password.isBlank() || password.length < 8 || !includeNumber || !includesCapitalLetter -> {
            Toast.makeText(context, "Please enter a valid password", Toast.LENGTH_SHORT).show()
        }

        else -> {
            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
            return true
        }

    }
    return false

}