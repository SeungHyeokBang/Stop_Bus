package com.example.stopbus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StopBusApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StopBusApp() {
    var busNumber by remember { mutableStateOf(TextFieldValue("")) }
    var message by remember { mutableStateOf("버스 도착 알림 테스트") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Stop Bus MVP") })
        },
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 카드 형태로 입력 영역
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("버스 번호 입력", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = busNumber,
                            onValueChange = { busNumber = it },
                            placeholder = { Text("예: 123") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(8.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        message = if (busNumber.text.isNotBlank()) {
                            "버스 ${busNumber.text} 도착 예정!"
                        } else {
                            "버스 번호를 입력해주세요"
                        }
                    },
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    Text("알림 테스트")
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun StopBusAppPreview() {
    StopBusApp()
}
