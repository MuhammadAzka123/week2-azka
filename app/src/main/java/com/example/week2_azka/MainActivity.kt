package com.example.week2_azka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.week2_azka.ui.theme.Week2azkaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week2azkaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IdentityPreview()
                }
            }
        }
    }
}

@Composable
fun IdentityPage() {
    Column {
        Image(
            painter = painterResource(
                id = R.drawable.foto_profil),
            contentDescription = "Foto Profil",
            modifier = Modifier.size(120.dp)
        )
        Text(
            text = "Muhammad Azka Zulkarnaen Lubis",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Divisi Mobile Development / 103022400048",
            fontSize = 18.sp,
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
        )
        Button(onClick = { }) {
            Text("Say Hi!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IdentityPreview() {
    IdentityPage()
}
