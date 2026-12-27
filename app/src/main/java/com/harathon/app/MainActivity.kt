package com.harathon.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF123C2E)
private val Gold = Color(0xFFD6B35A)
private val Page = Color(0xFFF5F6F3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(18,60,46)
        window.navigationBarColor = android.graphics.Color.rgb(18,60,46)
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                HarathonApp()
            }
        }
    }
}

@Composable
fun HarathonApp() {
    MaterialTheme(colorScheme = lightColorScheme(
        primary = Forest, secondary = Gold, background = Page,
        surface = Color.White, onSurface = Color(0xFF17231D)
    )) {
        Surface(Modifier.fillMaxSize(), color = Page) {
            Column(Modifier.fillMaxSize().padding(18.dp)) {
                Text("حَرْثُون", fontSize = 29.sp, fontWeight = FontWeight.Bold, color = Forest)
                Text("نظام المحاسبة وإدارة المحلات", color = Color(0xFF64736B))
                Spacer(Modifier.height(20.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Forest)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("الرصيد الحالي", color = Color.White.copy(alpha=.85f))
                        Spacer(Modifier.height(8.dp))
                        Text("0 ر.ي", color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                        Text("ابدأ بتسجيل أول عملية", color = Color.White.copy(alpha=.8f))
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text("الأقسام الرئيسية", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Forest)
                Spacer(Modifier.height(10.dp))
                val sections = listOf(
                    Section("العملاء", Icons.Default.Groups),
                    Section("المبيعات", Icons.Default.PointOfSale),
                    Section("الفواتير", Icons.Default.ReceiptLong),
                    Section("المخزون", Icons.Default.Inventory2),
                    Section("الصندوق", Icons.Default.AccountBalanceWallet),
                    Section("التقارير", Icons.Default.Assessment)
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(sections) { section ->
                        Card(shape=RoundedCornerShape(16.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
                            Column(
                                Modifier.fillMaxWidth().padding(18.dp),
                                horizontalAlignment=Alignment.CenterHorizontally
                            ) {
                                Icon(section.icon, contentDescription=null, tint=Forest)
                                Spacer(Modifier.height(9.dp))
                                Text(section.title, fontWeight=FontWeight.SemiBold, color=Forest)
                            }
                        }
                    }
                }
                Text("تصميم وبرمجة حارث الجعشني", color=Color(0xFF7A847E), fontSize=12.sp)
            }
        }
    }
}

private data class Section(val title:String, val icon:ImageVector)
