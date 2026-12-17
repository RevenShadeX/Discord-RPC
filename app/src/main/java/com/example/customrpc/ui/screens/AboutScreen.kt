package com.example.customrpc.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.customrpc.R
import com.example.customrpc.ui.theme.*

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().background(DiscordDarkBackground).statusBarsPadding()
            .navigationBarsPadding().padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_rvnx_launcher),
            contentDescription = "RVNX RPC app icon",
            modifier = Modifier.size(112.dp).clip(RoundedCornerShape(30.dp))
        )
        Spacer(Modifier.height(22.dp))
        Text("RVNX", color = DiscordDarkPrimary, fontSize = 13.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
        Text(stringResource(R.string.title_login), color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text(stringResource(R.string.about_version, "2.0"), color = DiscordDarkTextMuted, fontSize = 13.sp)
        Spacer(Modifier.height(30.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = DiscordDarkSecondary)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(stringResource(R.string.about_dev, "RevenShadeX"), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(7.dp))
                Text(stringResource(R.string.label_tagline1), color = DiscordDarkTextMuted, fontSize = 13.sp)
                Text(stringResource(R.string.label_tagline2), color = DiscordDarkTextMuted, fontSize = 13.sp)
                Spacer(Modifier.height(22.dp))
                Button(
                    onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/RevenShadeX/Discord-RPC"))) },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DiscordDarkPrimary)
                ) { Text(stringResource(R.string.btn_visit_repo), fontWeight = FontWeight.Bold) }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://paypal.me/gonzsky"))) },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.Favorite, contentDescription = null, tint = DiscordRed)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.btn_support_dev), color = Color.White)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        TextButton(onClick = onBack) { Text(stringResource(R.string.btn_back_dashboard), color = DiscordDarkTextMuted) }
    }
}
