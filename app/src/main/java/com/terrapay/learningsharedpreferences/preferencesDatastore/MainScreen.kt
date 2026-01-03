package com.terrapay.learningsharedpreferences.preferencesDatastore

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch


@Composable
fun MainScreen(modifier: Modifier = Modifier, prefUtils: PrefUtils) {



    var email by  remember { mutableStateOf("") }
    var password by  remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var storedInfo by remember { mutableStateOf("") }

    val coroutineScope = rememberCoroutineScope()

    val context = LocalContext.current


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(value = email, onValueChange = {
            email = it
        }, label = {
            Text(
                text = "Enter Email"
            )
        })

        Spacer(modifier = Modifier.height(12.dp))

        TextField(value = password, onValueChange = {
            password = it
        }, label = {
            Text(
                text = "Enter Password"
            )
        })

        Spacer(modifier = Modifier.height(12.dp))

        TextField(value = date, onValueChange = {
            date = it
        }, label = {
            Text(
                text = "Enter Date"
            )
        })

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            coroutineScope.launch {
                prefUtils.saveData(email, password, date)
            }
            Toast.makeText(context, "Data saved...", Toast.LENGTH_SHORT).show()
        }) {
            Text(
                text = "Save"
            )
        }


        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "$storedInfo",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(24.dp))


        Button(onClick = {
            coroutineScope.launch {
                storedInfo = prefUtils.getData(email).toString()
            }
            Toast.makeText(context, "Data fetched..", Toast.LENGTH_SHORT).show()

        }) {
            Text(
                text = "fetch"
            )
        }


    }
}