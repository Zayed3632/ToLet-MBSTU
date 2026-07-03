package com.zayed.mbstu.tolet.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zayed.mbstu.tolet.R

data class Room(
    val id: String,
    val title: String,
    val location: String,
    val price: String,
    val seats: Int,
    val imageRes: Int,
    val category: String,
    val isFavorite: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onMenuClick: () -> Unit, onViewDetails: (Room) -> Unit) {
    var selectedCategory by remember { mutableStateOf("Bachelor") }
    
    // Dummy Data - Ready to be replaced by Firestore
    val featuredRooms = listOf(
        Room("1", "Premium Bachelor Room", "Santosh, Tangail", "5500", 2, R.drawable.house, "Bachelor"),
        Room("2", "Luxury Family Flat", "Kagmari, Tangail", "15000", 4, R.drawable.house, "Family"),
        Room("3", "Female Student Hostel", "Academy Road, Tangail", "3200", 3, R.drawable.house, "Female"),
        Room("4", "Cozy Sublet Room", "Santosh, Tangail", "4500", 1, R.drawable.house, "Sublet"),
        Room("5", "Spacious Bachelor Suite", "Main Road, Tangail", "6000", 2, R.drawable.house, "Bachelor")
    )

    val latestRooms = listOf(
        Room("6", "New Bachelor Point", "Santosh, Tangail", "5000", 2, R.drawable.house, "Bachelor"),
        Room("7", "Quiet Family Home", "Kagmari, Tangail", "12000", 3, R.drawable.house, "Family"),
        Room("8", "Modern Student Hostel", "Santosh, Tangail", "3500", 2, R.drawable.house, "Female"),
        Room("9", "Affordable Sublet", "Kagmari, Tangail", "4000", 1, R.drawable.house, "Sublet"),
        Room("10", "Grand Family Apartment", "Main Road, Tangail", "20000", 5, R.drawable.house, "Family")
    )

    Scaffold(
        topBar = { HomeTopBar(onMenuClick) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF8F9FA))
        ) {
            item { SearchSection() }
            item { CategorySection(selectedCategory) { selectedCategory = it } }
            
            item {
                SectionTitle("Featured Rooms")
            }
            
            items(featuredRooms) { room ->
                RoomCard(room, onViewDetails)
            }

            item {
                SectionTitle("Latest Rooms")
            }

            items(latestRooms) { room ->
                RoomCard(room, onViewDetails)
            }
            
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(onMenuClick: () -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                "ToLet",
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0B1F3A)
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color(0xFF0B1F3A))
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Outlined.Notifications, contentDescription = "Notifications", tint = Color(0xFF0B1F3A))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchSection() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = { Text("Search rooms, flats or hostels...", fontSize = 14.sp) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        shape = RoundedCornerShape(30.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = Color(0xFF0B1F3A),
            unfocusedBorderColor = Color.LightGray
        ),
        singleLine = true
    )
}

@Composable
fun CategorySection(selected: String, onSelect: (String) -> Unit) {
    val categories = listOf(
        "Bachelor" to Icons.Default.Person,
        "Family" to Icons.Default.Groups,
        "Female" to Icons.Default.Woman,
        "Sublet" to Icons.Default.MeetingRoom
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(vertical = 10.dp)
    ) {
        items(categories) { category ->
            FilterChip(
                selected = selected == category.first,
                onClick = { onSelect(category.first) },
                label = { Text(category.first) },
                leadingIcon = {
                    Icon(
                        category.second,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                },
                shape = RoundedCornerShape(20.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF0B1F3A),
                    selectedLabelColor = Color.White,
                    selectedLeadingIconColor = Color.White
                )
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF0B1F3A)
    )
}

@Composable
fun RoomCard(room: Room, onViewDetails: (Room) -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Image(
                    painter = painterResource(id = room.imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(Color.White.copy(alpha = 0.6f), RoundedCornerShape(50))
                ) {
                    Icon(
                        imageVector = if (room.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (room.isFavorite) Color.Red else Color.Gray
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = room.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0B1F3A)
                    )
                    Text(
                        text = "৳${room.price}/mo",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF800000)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = room.location,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.EventSeat,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Color(0xFF0B1F3A)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${room.seats} Seats Available",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Button(
                        onClick = { onViewDetails(room) },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0B1F3A))
                    ) {
                        Text("View Details", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
