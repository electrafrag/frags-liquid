package dev.frags.liquid.icons

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Icons() } }
}
@androidx.compose.runtime.Composable private fun Icons() {
 val names=listOf("Phone","Messages","Camera","Gallery","Settings","Browser","Music","Calendar","Clock","Maps","Mail","Files")
 MaterialTheme(colorScheme=darkColorScheme()) {
  Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF07111F),Color(0xFF101A2B)))).padding(20.dp)) {
   Text("FRAGS LIQUID",color=Color.White,letterSpacing=3.sp,fontSize=12.sp)
   Text("Icon collection",color=Color.White,style=MaterialTheme.typography.headlineMedium)
   LazyVerticalGrid(columns=GridCells.Fixed(3),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
    items(names) { name -> Column(Modifier.aspectRatio(1f).background(Color(0x332E9DFF),androidx.compose.foundation.shape.RoundedCornerShape(22.dp)).padding(10.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center) {
     Text(glyph(name),color=Color.White,fontSize=28.sp); Text(name,color=Color.White,fontSize=10.sp)
    } }
   }
   Text("Samsung Theme Park packaging is not yet validated.",color=Color(0xFFFFD18B),fontSize=12.sp)
  }
 }
}
private fun glyph(name:String)=when(name) { "Phone"->"⌕";"Messages"->"◌";"Camera"->"◎";"Gallery"->"▧";"Settings"->"⚙";"Browser"->"◉";"Music"->"♫";"Calendar"->"▦";"Clock"->"◷";"Maps"->"⌖";"Mail"->"✉";else->"▤" }
