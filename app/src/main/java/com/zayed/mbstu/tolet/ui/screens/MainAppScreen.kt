package com.zayed.mbstu.tolet.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zayed.mbstu.tolet.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.coroutines.launch

@Composable
fun MainAppScreen(onViewDetails: (Room) -> Unit, onLogout: () -> Unit) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedItem by remember { mutableStateOf("Home") }
    var selectedDeveloper by remember { mutableStateOf<Developer?>(null) }

    val drawerItems = listOf(
        DrawerItem("Home", Icons.Default.Home),
        DrawerItem("My Account", Icons.Default.Person),
        DrawerItem("Saved Rooms", Icons.Default.Favorite),
        DrawerItem("Post a Room", Icons.Default.Add),
        DrawerItem("Filter Rooms", Icons.Default.FilterList),
        DrawerItem("Nearby Rooms", Icons.Default.LocationOn),
        DrawerItem("Notifications", Icons.Default.Notifications),
        DrawerItem("Contact Support", Icons.AutoMirrored.Filled.Chat),
        DrawerItem("Rate App", Icons.Default.Star),
        DrawerItem("Share App", Icons.Default.Share),
        DrawerItem("Settings", Icons.Default.Settings),
        DrawerItem("Privacy Policy", Icons.Default.Lock),
        DrawerItem("Terms & Conditions", Icons.Default.Description),
        DrawerItem("About App", Icons.Default.Info),
        DrawerItem("About Developer", Icons.Default.Code),
        DrawerItem("Logout", Icons.AutoMirrored.Filled.Logout),
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
                modifier = Modifier.width(320.dp)
            ) {
                DrawerHeader()
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(12.dp))
                    drawerItems.forEach { item ->
                        NavigationDrawerItem(
                            label = { Text(item.title, fontWeight = FontWeight.Medium) },
                            selected = selectedItem == item.title,
                            onClick = {
                                if (item.title == "Logout") {
                                    onLogout()
                                } else {
                                    if (selectedItem != item.title) {
                                        selectedDeveloper = null
                                    }
                                    selectedItem = item.title
                                }
                                scope.launch { drawerState.close() }
                            },
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                            shape = RoundedCornerShape(12.dp),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xFF8B5E3C).copy(alpha = 0.1f),
                                selectedIconColor = Color(0xFF8B5E3C),
                                selectedTextColor = Color(0xFF8B5E3C),
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.DarkGray
                            )
                        )
                    }
                }
            }
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedItem) {
                "Home" -> HomeScreen(
                    onMenuClick = { scope.launch { drawerState.open() } },
                    onViewDetails = onViewDetails
                )
                "About Developer" -> {
                    if (selectedDeveloper == null) {
                        DeveloperListScreen(
                            onDeveloperClick = { selectedDeveloper = it },
                            onMenuClick = { scope.launch { drawerState.open() } }
                        )
                    } else {
                        DeveloperDetailsScreen(
                            developer = selectedDeveloper!!,
                            onBack = { selectedDeveloper = null }
                        )
                    }
                }
                else -> PlaceholderScreen(
                    title = selectedItem,
                    onMenuClick = { scope.launch { drawerState.open() } }
                )
            }
        }
    }
}

data class DrawerItem(val title: String, val icon: ImageVector)

@Composable
fun DrawerHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color(0xFF8B5E3C)) // Brown
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Bottom
    ) {
        Image(
            painter = painterResource(id = R.drawable.house), // Use your actual profile image res
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Zayed Ahmed",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "zayed.mbstu@gmail.com",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 14.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceholderScreen(title: String, onMenuClick: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF0B1F3A)) },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color(0xFF0B1F3A))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF8F9FA)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp),
                    tint = Color.LightGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$title Screen",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.Gray
                )
                Text(
                    text = "This feature is coming soon!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }
    }
}
