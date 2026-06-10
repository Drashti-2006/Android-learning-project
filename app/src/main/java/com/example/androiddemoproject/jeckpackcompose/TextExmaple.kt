package com.example.androiddemoproject.jeckpackcompose

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue


//@Preview(showBackground = true , showSystemUi = true)
@Composable

fun TextExmaple() {
    Text(
        text = "Mission Android 2026",
        color = Color.Blue,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        letterSpacing = 2.sp,
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextFieldExample() {
    var name by remember { mutableStateOf("") }
    // remember user ae enter kreli value ne yad rakhe
    // mutableStateOf Ui ne update kre


    TextField(
        value = name,
        onValueChange = { name = it },
        label = {
            Text(text = "Enter your name")
        },
        // label ma useer input enter kre tyre enter your name vada text uper ni tarf jay
        placeholder = {
            Text(text = "Enter your name")
        },
        // placeholder ae user input enteer kre tyre enter your name vado mess hide thay jay
        leadingIcon = {
            Text(
                text = "*",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        //text file na start ma show thse--leadingIcon
        trailingIcon = {
            Text(
                text = "#",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        //text file na end ma show thse -- trailingIcon
        singleLine = true,
        shape = RoundedCornerShape(size = 25.dp),
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = Color.Green,
        ),
    )
}

/*@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextFieldExample() {

    var name = remember { mutableStateOf("") };

    TextField(
        value = name.value,
        onValueChange = {},

    )
}*/


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OutLineTextFieldExample() {
    var name by remember { mutableStateOf("") }


    OutlinedTextField(
        value = name,
        onValueChange = { name = it },

        label = {
            Text("Enter your name")
        },
        leadingIcon = {
            Text(
                text = "*",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        //text file na start ma show thse--leadingIcon
        trailingIcon = {
            Text(
                text = "#",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        //text file na end ma show thse -- trailingIcon
        singleLine = true,
        shape = RoundedCornerShape(size = 15.dp),
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = Color.Green,
        )
    )

}