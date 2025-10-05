package com.galos.foodmanagementsystem

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// Define data structure for navigation items
data class NavItem(
  val label: String,
  val icon: ImageVector,
  val route: String
)

@Composable
fun MyBottomNavigationBar(modifier: Modifier) {
  // Define your navigation items
  val items = listOf(
    NavItem("Home", Icons.Filled.Home, "home"),
    NavItem("Favorites", Icons.Filled.Favorite, "favorites"),
    NavItem("Settings", Icons.Filled.Settings, "settings")
  )

  var selectedItemIndex by remember { mutableIntStateOf(0) }

  NavigationBar(
    containerColor = Color.Blue,
    contentColor = MaterialTheme.colorScheme.primary,
  ) {
    items.forEachIndexed { index, item ->
      NavigationBarItem(
        selected = selectedItemIndex == index,
        onClick = {
          selectedItemIndex = index
          // TODO: Handle navigation to the selected route (item.route)
        },
        label = { Text(item.label, color = Color.White) },
        icon = { Icon(item.icon, contentDescription = item.label, tint = Color.White) }
      )
    }
  }

}
