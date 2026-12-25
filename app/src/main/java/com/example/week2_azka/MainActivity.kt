package com.example.week2_azka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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

}

@Preview(showBackground = true)
@Composable
fun IdentityPreview() {

}
