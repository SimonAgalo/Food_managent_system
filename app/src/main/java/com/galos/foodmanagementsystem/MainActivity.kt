package com.galos.foodmanagementsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.galos.foodmanagementsystem.pages.AuthViewModel
import com.galos.foodmanagementsystem.ui.theme.FoodManagementSystemTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val authViewModel : AuthViewModel by viewModels()
    setContent {
      FoodManagementSystemTheme {
        MainScreen(authViewModel = authViewModel)
//        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//          MainScreen(modifier =  Modifier.padding(innerPadding),authViewModel = authViewModel)
//        }
      }
    }
  }
}


