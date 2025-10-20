package com.example.canadasalah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.canadasalah.navigator.AppNavGraph
import com.example.canadasalah.ui.theme.CanadaSalahTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            CanadaSalahTheme {
                AppNavGraph(navController)

            }
        }
    }
}

