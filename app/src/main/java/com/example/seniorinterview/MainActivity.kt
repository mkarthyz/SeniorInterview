package com.example.seniorinterview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import com.example.seniorinterview.ui.theme.SeniorInterviewTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.seniorinterview.navigation.Navigator

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SeniorInterviewTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    val jsonString = loadJSONFromAsset(LocalContext.current, "hotels_response.json")
                    val hotels = remember { parseHotelsFromJson2(jsonString.orEmpty()) }
                    Navigator(hotels, modifier = Modifier.padding(it))
                }
            }
        }
    }
}



