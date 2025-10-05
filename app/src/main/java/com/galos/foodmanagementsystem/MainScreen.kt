package com.galos.foodmanagementsystem


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.galos.foodmanagementsystem.pages.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(authViewModel: AuthViewModel) {
  var presses by remember { mutableIntStateOf(0) }
  val state = rememberScrollState()
//  val authViewModel : AuthViewModel by viewModels()
//  LaunchedEffect(Unit) { state.animateScrollTo(10) }

  Scaffold(
    topBar = {
      TopAppBar(
        colors = topAppBarColors(
          containerColor = Color.Blue,
          titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        title = {
//          Text("Galos")
          Text(modifier = Modifier.fillMaxWidth(),
            text = "Galos",
            color = Color.White,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
          )
        }
      )
    },
    bottomBar = {
      BottomAppBar{
        MyBottomNavigationBar(modifier = Modifier)
      }
    },
    floatingActionButton = {
      FloatingActionButton(onClick = { presses++ },
//        modifier = Modifier.size(80.dp),
//        shape = ShapeDefaults.Small,
        containerColor = Color.Blue,
        contentColor = Color.White
      ) {
        Icon(Icons.Default.Add, contentDescription = "Add")
      }
    }
  ) { innerPadding ->
    // Content here.......
    Column(
      modifier = Modifier
        .padding(innerPadding)
        .verticalScroll(state),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
//      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {

//      OutLineTextFieldSample()
      MyAppNavigation(authViewModel = authViewModel)


    }
  }
}
