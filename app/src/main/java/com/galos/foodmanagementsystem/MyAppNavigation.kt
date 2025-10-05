package com.galos.foodmanagementsystem

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.galos.foodmanagementsystem.pages.AuthViewModel
import com.galos.foodmanagementsystem.pages.HomePage
import com.galos.foodmanagementsystem.pages.LoginPage
import com.galos.foodmanagementsystem.pages.SignupPage

@Composable
fun MyAppNavigation(modifier: Modifier = Modifier,authViewModel: AuthViewModel) {
  val navController = rememberNavController()
  NavHost(navController = navController, startDestination = "login", builder = {
    composable("login"){
      LoginPage(modifier,navController,authViewModel)
    }
    composable("signup"){
      SignupPage(modifier,navController,authViewModel)
    }
    composable("home"){
      HomePage(modifier,navController,authViewModel)
    }
  })
}