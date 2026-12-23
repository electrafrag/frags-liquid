package dev.frags.liquid.widgets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Studio() } }
}
@Composable private fun Studio() {
 var tint by remember { mutableStateOf(Color(0xFF75C9FF)) }
 var opacity by remember { mutableFloatStateOf(.22f) }
 val types = listOf("Clock", "Date", "Battery", "Media", "Photo", "Text", "Weather")
 MaterialTheme(colorScheme = darkColorScheme()) {
  Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF07111F), Color(0xFF101A2B)))).padding(20.dp)) {
   Text("FRAGS LIQUID", color=Color.White, fontSize=12.sp, letterSpacing=3.sp)
   Text("Widget studio", color=Color.White, style=MaterialTheme.typography.headlineMedium)
   Text("Curved refraction preview requires a supplied backdrop image.", color=Color(0xFFA8BED5))
   Spacer(Modifier.height(20.dp))
   Box(Modifier.fillMaxWidth().height(150.dp).background(tint.copy(alpha=opacity), androidx.compose.foundation.shape.RoundedCornerShape(28.dp)).padding(18.dp)) {
    Column(Modifier.align(Alignment.CenterStart)) {
     Text("09:41", color=Color.White, fontSize=44.sp)
     Text("LIQUID MATERIAL", color=Color.White.copy(alpha=.8f), letterSpacing=2.sp)
    }
   }
   Text("Tint", color=Color.White)
   Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
    listOf(Color(0xFF75C9FF), Color(0xFFC5A2FF), Color(0xFF8CFFD0), Color(0xFFFFB88A), Color.White).forEach { c ->
     Surface(onClick={tint=c}, color=c, shape=androidx.compose.foundation.shape.CircleShape, modifier=Modifier.size(34.dp)) {}
    }
   }
   Text("Opacity ${(opacity*100).toInt()}%", color=Color.White)
   Slider(value=opacity, onValueChange={opacity=it}, valueRange=.06f.. .55f)
   Text("WIDGET TYPES", color=Color.White, letterSpacing=2.sp)
   LazyVerticalGrid(columns=GridCells.Fixed(2), horizontalArrangement=Arrangement.spacedBy(10.dp), verticalArrangement=Arrangement.spacedBy(10.dp)) {
    items(types) { type -> Surface(color=Color(0x332E9DFF), shape=androidx.compose.foundation.shape.RoundedCornerShape(16.dp), modifier=Modifier.fillMaxWidth().height(60.dp)) { Box(contentAlignment=Alignment.CenterStart, modifier=Modifier.padding(14.dp)) { Text(type, color=Color.White) } } }
   }
  }
 }
}
