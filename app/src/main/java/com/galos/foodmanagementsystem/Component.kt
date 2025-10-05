package com.galos.foodmanagementsystem

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OutLineTextFieldSample() {
  var text by remember { mutableStateOf(TextFieldValue("")) }
  var name by remember { mutableStateOf(TextFieldValue("")) }
  var inputValue by remember { mutableStateOf(TextFieldValue("")) }
  OutlinedTextField(
    modifier = Modifier.padding(all = 16.dp),
    value = text,
    label = { Text(modifier = Modifier.fillMaxWidth().padding(12.dp),
      fontSize = 24.sp,
      text = "Add Title",

      ) },
    onValueChange = {
      text = it
    }
  )
  OutlinedTextField(
    modifier = Modifier.padding(all = 16.dp),
    value = name,
    label = { Text(modifier = Modifier.fillMaxWidth().padding(12.dp),
      fontSize = 24.sp,
      text = "Description",

      ) },
    onValueChange = {
      name = it
    }
  )

  TextField(
    value = inputValue,
    onValueChange = { inputValue = it },
    modifier = Modifier
      .padding(all = 16.dp)
      .fillMaxWidth(),
    label = {Text(text= "Type of food")}
  )
}

