package com.example.thuchanh2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticeApp()
        }
    }
}

@Composable
fun PracticeApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("exercise1") { NumberInputScreen(navController) }
        composable("exercise2") { EmailInputScreen(navController) }
        composable("exercise3") { OldInputScreen(navController) }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Thực hành tuần 2") }) }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { navController.navigate("exercise1") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Bài 1: Nhập số → Tạo danh sách") }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("exercise2") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Bài 2: Kiểm tra Email") }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("exercise3") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Bài 3: Nhập tên & tuổi") }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumberInputScreen(navController: NavController) {
    var input by remember { mutableStateOf("") }
    var numbers by remember { mutableStateOf(listOf<Int>()) }
    var error by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thực hành 01 - Nhập số") },
                navigationIcon = {
                    TextButton(onClick = { navController.navigateUp() }) { Text("←") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)

        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Nhập vào số lượng") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    try {
                        val count = input.toInt()
                        numbers = (1..count).toList()
                        error = ""
                    } catch (e: Exception) {
                        error = "Dữ liệu bạn nhập không hợp lệ"
                        numbers = emptyList()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) { Text("Tạo") }

            if (error.isNotEmpty()) Text(error, color = MaterialTheme.colorScheme.error)

            LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
                items(numbers) { num ->
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(num.toString())
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailInputScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thực hành 02 - Kiểm tra Email") },
                navigationIcon = {
                    TextButton(onClick = { navController.navigateUp() }) { Text("←") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    when {
                        email.isBlank() -> message = "Email không hợp lệ"
                        !email.contains("@") -> message = "Email không đúng định dạng"
                        else -> message = "Bạn đã nhập email hợp lệ"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) { Text("Kiểm tra") }

            if (message.isNotEmpty()) Text(message, color = MaterialTheme.colorScheme.error)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OldInputScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var ageInput by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thực hành 03 - Tên & Tuổi") },
                navigationIcon = {
                    TextButton(onClick = { navController.navigateUp() }) { Text("←") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Họ và tên") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = ageInput,
                onValueChange = { ageInput = it },
                label = { Text("Tuổi") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Button(
                onClick = {
                    val age = ageInput.toIntOrNull()
                    result = if (age == null) {
                        "Tuổi không hợp lệ"
                    } else {
                        when {
                            age > 65 -> "Người già"
                            age > 6 -> "Người lớn"
                            age >= 2 -> "Trẻ em"
                            else -> "Em bé"
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) { Text("Kiểm tra") }

            if (result.isNotEmpty()) Text(result, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun UIBasic(){
    var content by remember { mutableStateOf("hello") }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "My First App", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = content, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            content = "I'm Nguyen Van A"
        }) {
            Text(text = "Say Hi!")
        }
    }
}