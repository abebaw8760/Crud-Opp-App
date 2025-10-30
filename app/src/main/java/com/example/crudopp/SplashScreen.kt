package com.example.crudopp

import android.window.SplashScreen
import androidx.compose.animation.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(){
    var progress by remember { mutableStateOf(0f) }
    var isVisible by remember { mutableStateOf(true) }
    val  scale = remember{ androidx.compose.animation.core.Animatable(0f) }

    var rotationState by remember { mutableStateOf(0f) }
    val rotation by animateFloatAsState(targetValue = rotationState)

    LaunchedEffect (Unit){


        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 3000, easing = FastOutSlowInEasing))
      while (progress < 1f){

          progress += 0.02f

          rotationState +=  10f
          if (rotationState >= 360f){
              rotationState = 360f
          }
          delay(100)
      }
        delay(1000)
        isVisible = false


    }

    if(isVisible){


        Box(
            modifier = Modifier.fillMaxSize()
        ){
            Image(
                painter = painterResource(id = R.drawable.green),
                contentDescription = "Background image", // Good practice for accessibility
                modifier = Modifier.fillMaxSize(), // This makes the Image fill the entire available space
                contentScale = ContentScale.Crop   // This scales the image to fill the bounds, cropping any excess
            )
            Column (
                modifier = Modifier.fillMaxSize().background(Color.White.copy(alpha = 0f)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){

                Box(
                    modifier = Modifier.background(Color.White.copy(alpha = 0f)).graphicsLayer { rotationY = rotation },
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        text = "G",
                        fontSize = 500.sp,
                        color = Color.Gray.copy(alpha = 0.5f),
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.offset(x = 10.dp, y = 10.dp)

                    )

                    Text(
                        text = "G",
                        fontSize = 500.sp,
                        color = Color.Green,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.scale(scale.value)

                    )
                    Spacer(modifier = Modifier.height(32.dp))

                }
                Box {
                    Text(
                        text = "Welcome To Green Shop",
                        fontSize = 16.sp,
                        color = Color.Green,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box{
                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier.height(4.dp),
                        color = Color.Green,
                        trackColor = Color.Gray

                    )
                }

            }
        }

    }
    else{
        NavGraph()
    }

}

@Preview(showBackground = true)
@Composable
fun SplashPreview(){
    SplashScreen()
}