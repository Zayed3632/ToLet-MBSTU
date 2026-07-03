package com.zayed.mbstu.tolet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zayed.mbstu.tolet.ui.screens.*
import com.zayed.mbstu.tolet.ui.theme.ToletTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ToletTheme {

                var currentScreen by remember { mutableStateOf("splash") }
                var selectedRoom by remember { mutableStateOf<Room?>(null) }

                when (currentScreen) {
                    "splash" -> {
                        SplashScreen(
                            onAnimationFinished = {
                                currentScreen = "welcome"
                            }
                        )
                    }
                    "welcome" -> {
                        WelcomeScreen(
                            onLoginClick = { currentScreen = "login" },
                            onSignUpClick = { currentScreen = "signup" }
                        )
                    }
                    "login" -> {
                        LoginScreen(
                            onSignUpClick = { currentScreen = "signup" },
                            onLoginSuccess = { currentScreen = "home" }
                        )
                    }
                    "signup" -> {
                        SignUpScreen(
                            onLoginClick = { currentScreen = "login" },
                            onSignUpSuccess = { currentScreen = "home" }
                        )
                    }
                    "home" -> {
                        MainAppScreen(
                            onViewDetails = { room ->
                                selectedRoom = room
                                currentScreen = "room_details"
                            },
                            onLogout = { currentScreen = "welcome" }
                        )
                    }
                    "room_details" -> {
                        selectedRoom?.let { room ->
                            RoomDetailsScreen(
                                room = room,
                                onBack = { currentScreen = "home" }
                            )
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun SplashScreen(onAnimationFinished: () -> Unit) {

    LaunchedEffect(Unit) {
        delay(1.seconds)
        onAnimationFinished()
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.house),
            contentDescription = "Splash Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
    }
}

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        // Background Image
        Image(
            painter = painterResource(id = R.drawable.house),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.0f
                    scaleY = 1.0f
                },
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // App Logo
            Spacer(modifier = Modifier.size(120.dp))

            Spacer(modifier = Modifier.height(20.dp))

            // Welcome Text
            Text(
                text = "Welcome to ToLet App",
                style = TextStyle(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFF9800),
                            Color(0xFFFFC107),
                            Color(0xFFFF5722)
                        )
                    ),
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Authentication Choice Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Log In Button
                Button(
                    onClick = onLoginClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF800000), // Maroon
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Log In",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Already have an account?\nLog in to continue.",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // OR Divider
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "OR",
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Sign Up Button
                Button(
                    onClick = onSignUpClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0B1F3A), // Navy Blue
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Sign Up",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Don't have an account?\nCreate a new account.",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }

        }
    }
}
