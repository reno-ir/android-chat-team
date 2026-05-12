package com.example.chatreno.ui.screens.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChatScreen(
    username: String
) {

    var message by remember {
        mutableStateOf("")
    }

    val messages = remember {
        mutableStateListOf(
            "Hola",
            "Bienvenido al chat"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Hola $username"
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            items(messages) { currentMessage ->

                Text(
                    text = currentMessage,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedTextField(
                value = message,

                onValueChange = {
                    message = it
                },

                modifier = Modifier.weight(1f),

                label = {
                    Text(text = "Mensaje")
                }
            )

            Button(
                onClick = {

                    if (message.isNotBlank()) {

                        messages.add(message)

                        message = ""
                    }
                }
            ) {

                Text(text = "Enviar")
            }
        }
    }
}