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
import com.example.chatreno.data.model.Message
import com.example.chatreno.ui.components.MessageBubble

@Composable
fun ChatScreen(
    username: String
) {
    var messageText by remember {
        mutableStateOf("")
    }
    val messages = remember {
        mutableStateListOf(

            Message(
                text = "Hola",
                sender = "Sistema"
            ),
            Message(
                text = "Bienvenido al chat",
                sender = "Sistema"
            )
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

                MessageBubble(
                    message = currentMessage,
                    currentUser = username
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = messageText,
                onValueChange = {
                    messageText = it
                },
                modifier = Modifier.weight(1f),
                label = {
                    Text(text = "Mensaje")
                }
            )
            Button(
                onClick = {
                    if (messageText.isNotBlank()) {
                        messages.add(
                            Message(
                                text = messageText,
                                sender = username
                            )
                        )
                        messageText = ""
                    }
                }
            ) {
                Text(text = "Enviar")
            }
        }
    }
}