package com.example.customrpc.ui.screens

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.customrpc.R
import com.example.customrpc.RpcService
import com.example.customrpc.ui.components.PresencePreview
import com.example.customrpc.ui.theme.*

@Composable
fun DashboardScreen(
    sharedPref: android.content.SharedPreferences,
    isConnected: Boolean,
    isNetworkAvailable: Boolean,
    message: String,
    onNavigateSettings: () -> Unit,
    onNavigateAbout: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val pm = context.getSystemService(android.os.PowerManager::class.java)
    val isBatteryOptimized = pm != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
        !pm.isIgnoringBatteryOptimizations(context.packageName)

    val statusColor = when {
        isConnected -> DiscordGreen
        message.contains("Connecting", true) || message.contains("Identifying", true) -> DiscordYellow
        else -> DiscordRed
    }
    val statusLabel = when {
        isConnected -> stringResource(R.string.status_online)
        message.contains("Connecting", true) || message.contains("Identifying", true) -> stringResource(R.string.status_connecting)
        !isNetworkAvailable -> stringResource(R.string.status_no_internet)
        else -> stringResource(R.string.status_offline)
    }

    val appId = sharedPref.getString("appId", "") ?: ""
    val appName = sharedPref.getString("appName", "Custom RPC") ?: "Custom RPC"
    val type = sharedPref.getInt("activityType", 0)
    val details = sharedPref.getString("details", "") ?: ""
    val state = sharedPref.getString("state", "") ?: ""
    val largeKey = sharedPref.getString("largeImageKey", "") ?: ""
    val smallKey = sharedPref.getString("smallImageKey", "") ?: ""
    val tsMode = sharedPref.getInt("timestampMode", 0)
    val startTime = sharedPref.getLong("customStartTime", 0L).takeIf { it != 0L }
    val endTime = sharedPref.getLong("customEndTime", 0L).takeIf { it != 0L }

    Column(
        modifier = Modifier.fillMaxSize().background(DiscordDarkBackground)
            .statusBarsPadding().navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 22.dp, end = 16.dp, top = 18.dp, bottom = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("RVNX", color = DiscordDarkPrimary, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                Text(stringResource(R.string.title_dashboard), color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = onNavigateSettings) {
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = DiscordDarkText)
            }
            IconButton(onClick = onNavigateAbout) {
                Icon(Icons.Default.Info, contentDescription = "About", tint = DiscordDarkText)
            }
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = DiscordDarkSecondary)
            ) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(10.dp).background(statusColor, CircleShape)
                        )
                        Spacer(Modifier.width(9.dp))
                        Text(statusLabel.uppercase(), color = statusColor, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                        Spacer(Modifier.weight(1f))
                        Text("RPC STATUS", color = DiscordDarkTextMuted, fontSize = 10.sp, letterSpacing = 1.4.sp)
                    }
                    Spacer(Modifier.height(20.dp))
                    Text(
                        text = when {
                            isConnected -> "Your presence is live."
                            !isNetworkAvailable -> "Waiting for network."
                            else -> "Ready when you are."
                        },
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(message, color = DiscordDarkTextMuted, fontSize = 13.sp)
                    Spacer(Modifier.height(18.dp))
                    Button(
                        onClick = {
                            if (isConnected) {
                                val intent = Intent(context, RpcService::class.java).apply { action = RpcService.ACTION_STOP }
                                context.startService(intent)
                            } else {
                                if (!isNetworkAvailable) {
                                    Toast.makeText(context, context.getString(R.string.msg_action_requires_internet), Toast.LENGTH_SHORT).show()
                                    return@Button
                                }
                                val token = sharedPref.getString("token", "") ?: ""
                                val currentAppId = sharedPref.getString("appId", "") ?: ""
                                if (currentAppId.isBlank()) {
                                    Toast.makeText(context, context.getString(R.string.msg_no_app_id), Toast.LENGTH_SHORT).show()
                                    onNavigateSettings()
                                    return@Button
                                }
                                if (token.isNotBlank()) {
                                    val intent = Intent(context, RpcService::class.java).apply {
                                        action = RpcService.ACTION_START
                                        putExtra("TOKEN", token)
                                        putExtra("APP_NAME", sharedPref.getString("appName", "")?.ifBlank { "Custom RPC" })
                                    }
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) context.startForegroundService(intent)
                                    else context.startService(intent)
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(15.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isConnected) DiscordRed else DiscordDarkPrimary
                        )
                    ) {
                        Text(
                            if (isConnected) stringResource(R.string.btn_stop_connection)
                            else stringResource(R.string.btn_start_connection),
                            fontSize = 15.sp, fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (isBatteryOptimized) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2020)),
                    onClick = {
                        try {
                            val intent = Intent(android.provider.Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)
                            intent.data = Uri.parse("package:${context.packageName}")
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Please disable optimization in settings manually", Toast.LENGTH_LONG).show()
                        }
                    }
                ) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = DiscordYellow)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(stringResource(R.string.desc_battery_opt), color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text(stringResource(R.string.desc_battery_opt_fix), color = DiscordDarkTextMuted, fontSize = 11.sp)
                        }
                    }
                }
            }

            if (!isNetworkAvailable) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2020))
                ) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = DiscordRed)
                        Spacer(Modifier.width(12.dp))
                        Text(stringResource(R.string.msg_no_internet_warning), color = Color.White, fontSize = 12.sp)
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("LIVE PREVIEW", color = DiscordDarkTextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Text(stringResource(R.string.label_active_preview), color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                Text("DISCORD", color = DiscordDarkPrimary, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 1.2.sp)
            }
            PresencePreview(
                appId = appId, appName = appName, type = type, details = details, state = state,
                largeImageKey = largeKey, smallImageKey = smallKey, timestampMode = tsMode,
                startTime = startTime, endTime = endTime
            )
            OutlinedButton(
                onClick = {
                    sharedPref.edit().putString("token", "").apply()
                    val intent = Intent(context, RpcService::class.java).apply { action = RpcService.ACTION_STOP }
                    context.startService(intent)
                    onLogout()
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DiscordDarkTextMuted)
            ) {
                Text(stringResource(R.string.btn_logout), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
