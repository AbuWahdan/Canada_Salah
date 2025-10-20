//package com.example.presentation.screens.main
//
//import android.annotation.SuppressLint
//import android.os.Build
//import androidx.annotation.RequiresApi
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.Settings
//import androidx.compose.material.icons.filled.LocationOn
//import androidx.compose.material.icons.filled.Share
////import androidx.compose.material.icons.filled.Mosque
////import androidx.compose.material.icons.filled.ExpandMore
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.DropdownMenu
//import androidx.compose.material3.DropdownMenuItem
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import java.time.LocalTime
//import java.time.format.DateTimeFormatter
//
//// Color palette - Soft, eye-friendly colors
////val PrimaryGreen = Color(0xFF2E7D32)
////val LightGreen = Color(0xFFE8F5E8)
////val DarkGreen = Color(0xFF1B5E20)
////val BackgroundBeige = Color(0xFFFDF6E3)
////val CardWhite = Color(0xFFFFFFFF)
////val TextDark = Color(0xFF37474F)
////val TextLight = Color(0xFF78909C)
////val AccentGold = Color(0xFFD4AF37)
//
//data class PrayerTime(
//    val name: String,
//    val time: LocalTime,
//    val isNextPrayer: Boolean = false,
//    val iconRes: Int? = null
//)
//
//data class Mosque(
//    val id: String,
//    val name: String,
//    val location: String,
//    val distance: String
//)
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MainPrayersScreen(
//    onSearchClick: () -> Unit = {},
//    onSettingsClick: () -> Unit = {}
//) {
//    var selectedMosque by remember { mutableStateOf("Masjid Al-Haram") }
//    var mosqueDropdownExpanded by remember { mutableStateOf(false) }
//    val prayerTimes = remember { generatePrayerTimes() }
//    val mosques = remember { generateMosques() }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = {
//                    Column {
//                        Text(
//                            text = "Prayer Times",
//                            color = Color.White,
//                            fontWeight = FontWeight.Medium
//                        )
//                        Text(
//                            text = selectedMosque,
//                            color = Color.White.copy(alpha = 0.8f),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.Normal
//                        )
//                    }
//                },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = R
//                ),
//                actions = {
//                    // Search Button
//                    IconButton(onClick = onSearchClick) {
//                        Icon(
//                            imageVector = Icons.Default.Search,
//                            contentDescription = "Search Mosques",
//                            tint = Color.White
//                        )
//                    }
//
//                    // Settings Button
//                    IconButton(onClick = onSettingsClick) {
//                        Icon(
//                            imageVector = Icons.Default.Settings,
//                            contentDescription = "Settings",
//                            tint = Color.White
//                        )
//                    }
//                }
//            )
//        },
//        containerColor = BackgroundBeige
//    ) { paddingValues ->
//        MainPrayersContent(
//            modifier = Modifier.padding(paddingValues),
//            selectedMosque = selectedMosque,
//            onMosqueChange = { selectedMosque = it },
//            mosqueDropdownExpanded = mosqueDropdownExpanded,
//            onMosqueDropdownExpandedChange = { mosqueDropdownExpanded = it },
//            prayerTimes = prayerTimes,
//            mosques = mosques
//        )
//    }
//}
//
//@SuppressLint("NewApi")
//@Composable
//private fun MainPrayersContent(
//    modifier: Modifier = Modifier,
//    selectedMosque: String,
//    onMosqueChange: (String) -> Unit,
//    mosqueDropdownExpanded: Boolean,
//    onMosqueDropdownExpandedChange: (Boolean) -> Unit,
//    prayerTimes: List<PrayerTime>,
//    mosques: List<Mosque>
//) {
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .background(BackgroundBeige)
//            .padding(16.dp)
//    ) {
//        // Mosque Selection Card with Dropdown
//        MosqueSelectionCard(
//            selectedMosque = selectedMosque,
//            onMosqueChange = onMosqueChange,
//            expanded = mosqueDropdownExpanded,
//            onExpandedChange = onMosqueDropdownExpandedChange,
//            mosques = mosques,
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        // Current Date
//        Text(
//            text = "Today, November 15, 2024",
//            style = MaterialTheme.typography.bodyMedium,
//            color = TextLight,
//            modifier = Modifier.padding(bottom = 8.dp)
//        )
//
//        // Prayer Times
//        Text(
//            text = "Prayer Times",
//            style = MaterialTheme.typography.headlineSmall,
//            color = TextDark,
//            fontWeight = FontWeight.SemiBold,
//            modifier = Modifier.padding(bottom = 16.dp)
//        )
//
//        LazyColumn(
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            items(prayerTimes) { prayer ->
//                PrayerTimeCard(prayer = prayer)
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Sunrise Time Card
//        SunriseCard(
//            time = LocalTime.of(6, 45),
//            modifier = Modifier.fillMaxWidth()
//        )
//    }
//}
//
//@Composable
//private fun MosqueSelectionCard(
//    selectedMosque: String,
//    onMosqueChange: (String) -> Unit,
//    expanded: Boolean,
//    onExpandedChange: (Boolean) -> Unit,
//    mosques: List<Mosque>,
//    modifier: Modifier = Modifier
//) {
//    Box(modifier = modifier) {
//        Card(
//            modifier = Modifier.fillMaxWidth(),
//            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//            colors = CardDefaults.cardColors(containerColor = LightGreen),
//            onClick = { onExpandedChange(true) }
//        ) {
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(16.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Home,
//                    contentDescription = "Mosque",
//                    tint = PrimaryGreen,
//                    modifier = Modifier.size(24.dp)
//                )
//
//                Spacer(modifier = Modifier.width(12.dp))
//
//                Column(
//                    modifier = Modifier.weight(1f)
//                ) {
//                    Text(
//                        text = "Selected Mosque",
//                        style = MaterialTheme.typography.bodySmall,
//                        color = TextLight
//                    )
//                    Text(
//                        text = selectedMosque,
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = TextDark,
//                        fontWeight = FontWeight.Medium
//                    )
//                }
//
//                Spacer(modifier = Modifier.width(8.dp))
//
//                Icon(
//                    imageVector = Icons.Default.Share,
//                    contentDescription = "Expand",
//                    tint = PrimaryGreen
//                )
//            }
//        }
//
//        // Dropdown Menu
//        DropdownMenu(
//            expanded = expanded,
//            onDismissRequest = { onExpandedChange(false) },
//            modifier = Modifier
//                .fillMaxWidth(0.9f)
//                .background(CardWhite)
//        ) {
//            mosques.forEach { mosque ->
//                DropdownMenuItem(
//                    text = {
//                        Column {
//                            Text(
//                                text = mosque.name,
//                                color = TextDark,
//                                fontWeight = FontWeight.Medium
//                            )
//                            Text(
//                                text = mosque.location,
//                                color = TextLight,
//                                fontSize = 12.sp
//                            )
//                        }
//                    },
//                    onClick = {
//                        onMosqueChange(mosque.name)
//                        onExpandedChange(false)
//                    }
//                )
//            }
//        }
//    }
//}
//
//@SuppressLint("NewApi")
//@Composable
//private fun PrayerTimeCard(prayer: PrayerTime) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(80.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
//        colors = CardDefaults.cardColors(
//            containerColor = if (prayer.isNextPrayer) PrimaryGreen else CardWhite
//        ),
//        shape = RoundedCornerShape(12.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(horizontal = 20.dp),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Column {
//                Text(
//                    text = prayer.name,
//                    style = MaterialTheme.typography.bodyLarge,
//                    color = if (prayer.isNextPrayer) Color.White else TextDark,
//                    fontWeight = FontWeight.Medium,
//                    fontSize = 18.sp
//                )
//                if (prayer.isNextPrayer) {
//                    Text(
//                        text = "Next Prayer",
//                        style = MaterialTheme.typography.bodySmall,
//                        color = Color.White.copy(alpha = 0.8f)
//                    )
//                }
//            }
//
//            Text(
//                text = prayer.time.format(DateTimeFormatter.ofPattern("h:mm a")),
//                style = MaterialTheme.typography.headlineSmall,
//                color = if (prayer.isNextPrayer) Color.White else PrimaryGreen,
//                fontWeight = FontWeight.Bold,
//                fontSize = 20.sp
//            )
//        }
//    }
//}
//
//@RequiresApi(Build.VERSION_CODES.O)
//@Composable
//private fun SunriseCard(
//    time: LocalTime,
//    modifier: Modifier = Modifier
//) {
//    Card(
//        modifier = modifier,
//        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Icon(
//                imageVector = Icons.Default.LocationOn,
//                contentDescription = "Sunrise",
//                tint = AccentGold,
//                modifier = Modifier.size(24.dp)
//            )
//
//            Spacer(modifier = Modifier.width(12.dp))
//
//            Column {
//                Text(
//                    text = "Sunrise",
//                    style = MaterialTheme.typography.bodyLarge,
//                    color = TextDark,
//                    fontWeight = FontWeight.Medium
//                )
//                Text(
//                    text = time.format(DateTimeFormatter.ofPattern("h:mm a")),
//                    style = MaterialTheme.typography.bodyMedium,
//                    color = TextLight
//                )
//            }
//        }
//    }
//}
//
//// Sample data generation
//@SuppressLint("NewApi")
//private fun generatePrayerTimes(): List<PrayerTime> {
//    return listOf(
//        PrayerTime("Fajr", LocalTime.of(5, 30)),
//        PrayerTime("Sunrise", LocalTime.of(6, 45)),
//        PrayerTime("Dhuhr", LocalTime.of(12, 30), isNextPrayer = true),
//        PrayerTime("Asr", LocalTime.of(15, 45)),
//        PrayerTime("Maghrib", LocalTime.of(18, 20)),
//        PrayerTime("Isha", LocalTime.of(19, 45))
//    )
//}
//
//private fun generateMosques(): List<Mosque> {
//    return listOf(
//        Mosque("1", "Masjid Al-Haram", "Mecca, Saudi Arabia", "0 km"),
//        Mosque("2", "Masjid An-Nabawi", "Medina, Saudi Arabia", "0 km"),
//        Mosque("3", "Al-Aqsa Mosque", "Jerusalem, Palestine", "0 km"),
//        Mosque("4", "Sultan Ahmed Mosque", "Istanbul, Turkey", "2.5 km"),
//        Mosque("5", "Sheikh Zayed Mosque", "Abu Dhabi, UAE", "5.2 km")
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewMainPrayersScreen() {
//    MainPrayersScreen()
//}
//
//@RequiresApi(Build.VERSION_CODES.O)
//@Preview
//@Composable
//fun PreviewPrayerTimeCard() {
//    PrayerTimeCard(
//        prayer = PrayerTime("Fajr", LocalTime.of(5, 30))
//    )
//}