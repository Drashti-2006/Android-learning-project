package com.example.androiddemoproject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.core.provider.FontsContractCompat.Columns

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RowExmaple() {
    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Arrangement.Center
    ) {
        Text("Apple", fontSize = 30.sp)
        Text("BAnana", fontSize = 30.sp)
        Text("Grapes", fontSize = 30.sp)
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ColumnExmaple() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Arrangement.CenterHorizontally
    ) {
        Text("Login Here", fontSize = 30.sp)

        OutlinedTextField(
            value = "",
            onValueChange = { },
            label = { Text("Enter your name:") },
        )
        OutlinedTextField(
            value = "",
            onValueChange = { },
            label = { Text("Enter your Email:") },
        )
    }
}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun BoxExmaple() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            "Note-1",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
        Text(
            "Note-2",
            fontSize = 30.sp,
            modifier = Modifier.align((Alignment.TopEnd))
        )
        Text(
            "Note-3",
            fontSize = 30.sp,
            modifier = Modifier.align((Alignment.CenterStart))
        )
    }
}