package com.example.tugas3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "hal1") {
                composable("hal1") { Hal1(navController) }
                composable("register") { RegisterScreen(navController) }
                composable("hal2/{nim}/{nama}/{email}") { backStackEntry ->
                    val nim = backStackEntry.arguments?.getString("nim") ?: ""
                    val nama = backStackEntry.arguments?.getString("nama") ?: ""
                    val email = backStackEntry.arguments?.getString("email") ?: ""
                    Hal2(navController, nim, nama, email)
                }
            }
        }
    }
}
