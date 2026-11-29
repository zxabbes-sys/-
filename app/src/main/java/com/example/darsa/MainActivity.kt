package com.example.darsa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppTheme { MainScreen() } }
    }
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val primary = Color(0xFF7C3AED)
    MaterialTheme(
        colorScheme = lightColorScheme(primary = primary, background = Color(0xFFFAF5FF), surface = Color.White)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            content()
        }
    }
}

@Composable
fun MainScreen() {
    var currentTab by remember { mutableStateOf(0) }
    
    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "الرئيسية") },
                    label = { Text("الرئيسية") }
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    icon = { Icon(Icons.Filled.Settings, contentDescription = "الإعدادات") },
                    label = { Text("الإعدادات") }
                )
            }
        }
    ) { padding ->
        Box(
            Modifier.fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFFFAF5FF), Color(0xFFF3E8FF))))
                .padding(padding)
        ) {
            if (currentTab == 0) {
                HomeTab()
            } else {
                SettingsTab()
            }
        }
    }
}

@Composable
fun HomeTab() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("العلم نور 🌟", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7C3AED))
        Spacer(Modifier.height(20.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Text("▶ ابدأ الدراسة", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7C3AED))
            }
        }
        Spacer(Modifier.height(16.dp))
        
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Box(Modifier.size(100.dp).background(Color.White, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Text("الملاحظات 📝")
            }
            Box(Modifier.size(100.dp).background(Color.White, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Text("المهام ✅")
            }
            Box(Modifier.size(100.dp).background(Color.White, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Text("القرآن 📖")
            }
        }
    }
}

@Composable
fun SettingsTab() {
    Column(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("⚙️ الإعدادات", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7C3AED))
        Spacer(Modifier.height(20.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.profile_image),
                    contentDescription = "شعار التطبيق",
                    modifier = Modifier.size(100.dp).padding(4.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text("العلم نور", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("الإصدار 1.0", fontSize = 12.sp, color = Color.Gray)
            }
        }
        
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("الوضع الليلي 🌙", fontSize = 16.sp)
            Switch(checked = false, onCheckedChange = {})
        }
    }
}
