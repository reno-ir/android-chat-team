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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chatreno.ui.components.MessageBubble
import com.example.chatreno.viewmodel.ChatViewModel

@Composable
fun ChatScreen(
    username: String
) {

    val viewModel: ChatViewModel = viewModel()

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

            items(viewModel.messages) { currentMessage ->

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
                value = viewModel.messageText,

                onValueChange = { newText ->

                    viewModel.updateMessageText(newText)
                },

                modifier = Modifier.weight(1f),

                label = {
                    Text(text = "Mensaje")
                }
            )

            Button(
                onClick = {

                    viewModel.sendMessage(username)
                }
            ) {

                Text(text = "Enviar")
            }
        }
    }
}