package dev.frags.liquid.icons

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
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
   Text("12 original liquid-inspired vector icons",color=Color(0xFFA8BED5),fontSize=12.sp)
   Spacer(Modifier.height(16.dp))
   LazyVerticalGrid(columns=GridCells.Fixed(3),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
    items(names) { name -> Column(Modifier.aspectRatio(1f).background(Color(0x332E9DFF),androidx.compose.foundation.shape.RoundedCornerShape(22.dp)).padding(10.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center) {
     Image(painterResource(iconRes(name)),contentDescription=name,modifier=Modifier.size(44.dp))
     Spacer(Modifier.height(4.dp))
     Text(name,color=Color.White,fontSize=10.sp)
    } }
   }
   Spacer(Modifier.height(12.dp))
   Text("Theme Park: Icon → Create New → Iconpack → Frags Liquid Icons → Save → Apply.",color=Color(0xFFA8BED5),fontSize=11.sp)
  }
 }
}
private fun iconRes(name:String)=when(name) {
 "Phone"->R.drawable.ic_phone
 "Messages"->R.drawable.ic_messages
 "Camera"->R.drawable.ic_camera
 "Gallery"->R.drawable.ic_gallery
 "Settings"->R.drawable.ic_settings
 "Browser"->R.drawable.ic_browser
 "Music"->R.drawable.ic_music
 "Calendar"->R.drawable.ic_calendar
 "Clock"->R.drawable.ic_clock
 "Maps"->R.drawable.ic_maps
 "Mail"->R.drawable.ic_mail
 else->R.drawable.ic_files
}
