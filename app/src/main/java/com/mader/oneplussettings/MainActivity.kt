
package com.madar.oneplussettings

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17191D)
private val Muted = Color(0xFF777D87)
private val Accent = Color(0xFFE64B3C)
private val Surface = Color(0xFFF5F6F8)
private val PanelColor = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Accent,
                    onPrimary = Color.White,
                    background = Surface,
                    surface = PanelColor,
                    onSurface = Ink,
                    onSurfaceVariant = Muted
                )
            ) {
                SettingsHome(
                    onOpen = { action -> openSystemPage(action) }
                )
            }
        }
    }

    private fun openSystemPage(action: String) {
        val intent = when (action) {
            "wifi" -> Intent(Settings.ACTION_WIFI_SETTINGS)
            "bluetooth" -> Intent(Settings.ACTION_BLUETOOTH_SETTINGS)
            "network" -> Intent(Settings.ACTION_WIRELESS_SETTINGS)
            "display" -> Intent(Settings.ACTION_DISPLAY_SETTINGS)
            "sound" -> Intent("android.settings.SOUND_SETTINGS")
            "battery" -> Intent(Intent.ACTION_POWER_USAGE_SUMMARY)
            "storage" -> Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS)
            "apps" -> Intent(Settings.ACTION_APPLICATION_SETTINGS)
            "notifications" -> Intent("android.settings.NOTIFICATION_SETTINGS")
            "privacy" -> Intent(Settings.ACTION_PRIVACY_SETTINGS)
            "security" -> Intent(Settings.ACTION_SECURITY_SETTINGS)
            "location" -> Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
            "accessibility" -> Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            "date" -> Intent(Settings.ACTION_DATE_SETTINGS)
            "language" -> Intent(Settings.ACTION_LOCALE_SETTINGS)
            "about" -> Intent(Settings.ACTION_DEVICE_INFO_SETTINGS)
            else -> Intent(Settings.ACTION_SETTINGS)
        }

        try {
            startActivity(intent)
        } catch (_: Exception) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        }
    }
}

private data class SettingItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val action: String
)

private data class SettingGroup(
    val title: String,
    val items: List<SettingItem>
)

@Composable
private fun SettingsHome(onOpen: (String) -> Unit) {
    var query by remember { mutableStateOf("") }

    val groups = listOf(
        SettingGroup("Connectivity", listOf(
            SettingItem("Wi-Fi", "Networks and internet access", Icons.Rounded.Wifi, "wifi"),
            SettingItem("Bluetooth", "Connect devices and accessories", Icons.Rounded.Bluetooth, "bluetooth"),
            SettingItem("Mobile network", "SIM, mobile data and network", Icons.Rounded.SignalCellularAlt, "network"),
            SettingItem("Location", "Location access and permissions", Icons.Rounded.LocationOn, "location")
        )),
        SettingGroup("Personalization", listOf(
            SettingItem("Display & brightness", "Brightness, screen timeout and display", Icons.Rounded.Brightness6, "display"),
            SettingItem("Sound & vibration", "Volume, ringtone and vibration", Icons.Rounded.VolumeUp, "sound"),
            SettingItem("Notifications", "App notifications and lock screen", Icons.Rounded.NotificationsNone, "notifications"),
            SettingItem("Accessibility", "Display, interaction and accessibility", Icons.Rounded.AccessibilityNew, "accessibility")
        )),
        SettingGroup("System", listOf(
            SettingItem("Battery", "Battery usage and power settings", Icons.Rounded.BatteryChargingFull, "battery"),
            SettingItem("Storage", "Space used by apps and files", Icons.Rounded.Storage, "storage"),
            SettingItem("Apps", "Default apps and installed applications", Icons.Rounded.Apps, "apps"),
            SettingItem("Privacy", "Privacy dashboard and permissions", Icons.Rounded.Shield, "privacy"),
            SettingItem("Security", "Screen lock and device security", Icons.Rounded.Security, "security"),
            SettingItem("Language & input", "Languages, keyboard and input", Icons.Rounded.Language, "language"),
            SettingItem("Date & time", "Time zone and date format", Icons.Rounded.Schedule, "date"),
            SettingItem("About device", "Device information and Android version", Icons.Rounded.Info, "about")
        ))
    )

    val filtered = groups.map { group ->
        group.copy(
            items = group.items.filter {
                query.isBlank() ||
                    it.title.contains(query, true) ||
                    it.subtitle.contains(query, true)
            }
        )
    }.filter { it.items.isNotEmpty() }

    Scaffold(containerColor = Surface) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 22.dp,
                bottom = 32.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Settings",
                            fontSize = 31.sp,
                            fontWeight = FontWeight.Bold,
                            color = Ink
                        )
                        Text(
                            "Your device, your way",
                            color = Muted,
                            fontSize = 14.sp
                        )
                    }

                    Box(
                        Modifier
                            .size(44.dp)
                            .background(Accent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "N",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search settings") },
                    leadingIcon = {
                        Icon(Icons.Rounded.Search, null, tint = Muted)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Rounded.Close, null)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = PanelColor,
                        focusedContainerColor = PanelColor,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Accent
                    )
                )
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF20242B)
                    ),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpen("about") }
                ) {
                    Row(
                        Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(46.dp)
                                .background(Color(0xFF343A44), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.PhoneAndroid,
                                null,
                                tint = Color.White
                            )
                        }

                        Spacer(Modifier.width(14.dp))

                        Column(Modifier.weight(1f)) {
                            Text(
                                "Motorola Edge+",
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 17.sp
                            )
                            Text(
                                "Device information",
                                color = Color(0xFFB9C0CA),
                                fontSize = 12.sp
                            )
                        }

                        Icon(
                            Icons.Rounded.ChevronRight,
                            null,
                            tint = Color.White
                        )
                    }
                }
            }

            items(filtered) { group ->
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Text(
                        group.title.uppercase(),
                        color = Muted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.1.sp
                    )

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = PanelColor
                        ),
                        shape = RoundedCornerShape(22.dp)
                    ) {
                        Column {
                            group.items.forEachIndexed { index, item ->
                                SettingRow(
                                    item,
                                    onClick = { onOpen(item.action) }
                                )

                                if (index != group.items.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(
                                            start = 60.dp
                                        ),
                                        color = Color(0xFFEDEEF0),
                                        thickness = 0.7.dp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    "OnePlus-inspired interface • Independent companion app",
                    color = Muted,
                    fontSize = 11.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun SettingRow(
    item: SettingItem,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(38.dp)
                .background(Color(0xFFFFF0EE), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                item.icon,
                null,
                tint = Accent,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(Modifier.width(13.dp))

        Column(Modifier.weight(1f)) {
            Text(
                item.title,
                color = Ink,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
            Text(
                item.subtitle,
                color = Muted,
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }

        Icon(
            Icons.Rounded.ChevronRight,
            null,
            tint = Color(0xFF9AA0A8)
        )
    }
}
