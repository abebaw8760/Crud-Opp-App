// In: com/example/crudopp/ProfileListScreen.kt
package com.example.crudopp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProfileListScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    // Observe the user list from the ViewModel
    val userList by sharedViewModel.userList

    // Fetch data when the screen is first composed.
    // The `Unit` key means this effect runs only once when the composable enters the screen.
    LaunchedEffect(Unit) {
        sharedViewModel.fetchAllData()
    }

        Column(modifier = Modifier.fillMaxSize().background(color = Color.Black)) {
            // Top Bar with back button and title

            Row(
                modifier = Modifier
                    .padding(start = 15.dp, top = 15.dp, end = 15.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },

                ) {
                    Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "back_button", tint = Color.White)
                }
                Text(
                    text = "All Profiles",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // LazyColumn to display the list of profiles
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(userList) { user ->
                    ProfileCard(user = user)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

}

@Composable
fun ProfileCard(user: UserData) {
    Card(
        modifier = Modifier.padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Green.copy(alpha = 0.1f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
        ) {
        Column(
            modifier = Modifier.background(color = Color.Green.copy(alpha = 0.1f)).fillMaxWidth()
            .padding(16.dp)
        ) {
            Text(
                text = user.name,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Profession: ${user.profession}",
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Age: ${user.age}",
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "UserID: ${user.userID}",
                color = Color.Gray
            )
        }
    }
}

