package com.example.crudopp

import android.annotation.SuppressLint
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private object AnimationState {
    var hasAnimationPlayed = false
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
) {
    // Animation progress from 0f (start) to 1f (full 360 rotation) and back to 0f.
    val animationProgress = remember { Animatable(0f) }

    // This logic is now correct: it animates to 1 and back to 0, ensuring the
    // buttons return to their original position.
    LaunchedEffect(Unit) {
        if (!AnimationState.hasAnimationPlayed) {
            // Animate a full 360-degree rotation
            animationProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 2000, delayMillis = 500)
            )
            // Animate back to the start (unwind the rotation)
            animationProgress.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 2000, delayMillis = 200)
            )
            AnimationState.hasAnimationPlayed = true
        }
    }

    val buttonSize = 120.dp
    val spacerSize = 16.dp

    with(LocalDensity.current) {
        // --- New 360 Rotation From Original Position ---

        val radiusX = ((buttonSize / 2) + (spacerSize / 2)).toPx()
        val radiusY = ((buttonSize / 2) + (spacerSize / 2)).toPx()

        // 2. Define the original position of each button relative to the center of rotation.
        val greenOriginalX = -radiusX
        val greenOriginalY = -radiusY

        val yellowOriginalX = radiusX
        val yellowOriginalY = -radiusY

        val redOriginalX = 0f
        val redOriginalY = radiusY

        // 3. The current rotation angle is the progress * 360 degrees (2*PI radians).
        val rotationAngle = animationProgress.value * 2f * PI.toFloat()
        val cosAngle = cos(rotationAngle)
        val sinAngle = sin(rotationAngle)

        Scaffold(
            topBar = {

                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.Green)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ){

                    IconButton(
                        onClick = { navController.navigate(route = Screens.MainScreen.route) }

                    ) {
                        Icon(imageVector = Icons.Filled.Menu, contentDescription = "back_button", tint = Color.Black)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    TopAppBar(
                        title = {
                            Text("Green Shop")},
                        colors = androidx.compose.material3.TopAppBarDefaults.smallTopAppBarColors(
                            containerColor = Color.Green,
                            titleContentColor = Color.Black
                        )

                    ) }

                },

            bottomBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.Green.copy(alpha = 0.1f))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                   ){

                    IconButton(
                        onClick = { navController.navigate(route = Screens.MainScreen.route) }

                    ) {
                        Icon(imageVector = Icons.Filled.Home, contentDescription = "back_button", tint = Color.White)
                    }

                    IconButton(
                        onClick = { navController.navigate(route = Screens.AddDataScreen.route) }

                    ) {
                        Icon(imageVector = Icons.Filled.AddCircle, contentDescription = "back_button", tint = Color.White)
                    }
                    IconButton(
                        onClick = { navController.navigate(route = Screens.AddDataScreen.route) }

                    ) {
                        Icon(imageVector = Icons.Filled.Person, contentDescription = "back_button", tint = Color.White)
                    }
                    IconButton(
                        onClick = { navController.navigate(route = Screens.ManinClothScreen.route) }

                    ) {
                        Icon(imageVector = Icons.Filled.MailOutline, contentDescription = "back_button", tint = Color.White)
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .background(color = Color.Black)
                    .padding(innerPadding)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier.padding(16.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Green.copy(alpha = 0.1f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                ) {
                    // **FIX 1: Revert to Column/Row layout to set initial positions correctly.**
                    Column(
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row {
                            // --- Green Button ---
                            Button(
                                modifier = Modifier
                                    .size(buttonSize)
                                    .graphicsLayer {
                                        // 4. Use 2D rotation formula to find the new position
                                        val newX = greenOriginalX * cosAngle - greenOriginalY * sinAngle
                                        val newY = greenOriginalX * sinAngle + greenOriginalY * cosAngle
                                        // 5. The translation is the difference between the new and original positions
                                        translationX = newX - greenOriginalX
                                        translationY = newY - greenOriginalY
                                    },
                                onClick = { navController.navigate(route = Screens.AddDataScreen.route) },
                                colors = ButtonDefaults.buttonColors(Color.Green),
                            ) {
                                Text(text = "Add User Data", color = Color.Black, textAlign = TextAlign.Center)
                            }

                            Spacer(modifier = Modifier.width(spacerSize))

                            // --- Yellow Button ---
                            Button(
                                modifier = Modifier
                                    .size(buttonSize)
                                    .graphicsLayer {
                                        val newX = yellowOriginalX * cosAngle - yellowOriginalY * sinAngle
                                        val newY = yellowOriginalX * sinAngle + yellowOriginalY * cosAngle
                                        translationX = newX - yellowOriginalX
                                        translationY = newY - yellowOriginalY
                                    },
                                onClick = { navController.navigate(route = Screens.GetDataScreen.route) },
                                colors = ButtonDefaults.buttonColors(Color.Yellow)
                            ) {
                                Text(text = "Get / Update / Delete User", color = Color.Black, textAlign = TextAlign.Center)
                            }
                        }

                        Spacer(modifier = Modifier.height(spacerSize))

                        // --- Red Button ---
                        Button(
                            modifier = Modifier
                                .size(buttonSize)
                                .graphicsLayer {
                                    val newX = redOriginalX * cosAngle - redOriginalY * sinAngle
                                    val newY = redOriginalX * sinAngle + redOriginalY * cosAngle
                                    translationX = newX - redOriginalX
                                    translationY = newY - redOriginalY
                                },
                            onClick = { navController.navigate(route = Screens.ProfileListScreen.route) },
                            colors = ButtonDefaults.buttonColors(Color.Red)
                        ) {
                            Text(text = "View All Profiles", color = Color.Black, textAlign = TextAlign.Center)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    AnimationState.hasAnimationPlayed = false
    MainScreen(
        navController = rememberNavController()
    )
}