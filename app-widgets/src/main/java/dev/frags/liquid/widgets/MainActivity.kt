package dev.frags.liquid.widgets

import android.os.Bundle
import android.content.Context
import android.app.WallpaperManager
import android.graphics.Bitmap
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Paint
import android.graphics.LinearGradient
import android.graphics.Shader
import android.os.Build
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.glance.appwidget.updateAll
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import dev.frags.liquid.core.LiquidGlassPreview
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
 val context = LocalContext.current
 val scope = rememberCoroutineScope()
 val backdrop = remember { demoBackdrop(context) }
 var tint by remember { mutableStateOf(Color(0xFF75C9FF)) }
 var opacity by remember { mutableFloatStateOf(.22f) }
 var lensStrength by remember { mutableFloatStateOf(1f) }
 var radius by remember { mutableFloatStateOf(30f) }
 val types = listOf("Clock", "Date", "Battery", "Media", "Photo", "Text", "Weather")
 MaterialTheme(colorScheme = darkColorScheme()) {
  Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF07111F), Color(0xFF101A2B)))).padding(20.dp)) {
   Text("FRAGS LIQUID", color=Color.White, fontSize=12.sp, letterSpacing=3.sp)
   Text("Widget studio", color=Color.White, style=MaterialTheme.typography.headlineMedium)
   Text("Your wallpaper, refracted through a curved glass lens.", color=Color(0xFFA8BED5))
   Spacer(Modifier.height(20.dp))
   if (Build.VERSION.SDK_INT >= 33) {
    LiquidGlassPreview(backdrop, Modifier.fillMaxWidth().height(150.dp), strength = lensStrength, tint = tint.copy(alpha = opacity), cornerRadiusDp = radius)
   } else {
    Box(Modifier.fillMaxWidth().height(150.dp).background(tint.copy(alpha=opacity), androidx.compose.foundation.shape.RoundedCornerShape(28.dp)).padding(18.dp)) {
     Column(Modifier.align(Alignment.CenterStart)) {
      Text("09:41", color=Color.White, fontSize=44.sp)
      Text("COMPATIBILITY MATERIAL", color=Color.White.copy(alpha=.8f), letterSpacing=2.sp)
     }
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
   Text("Lens refraction  ${(lensStrength*100).toInt()}%", color=Color.White)
   Slider(value=lensStrength, onValueChange={lensStrength=it}, valueRange=.35f..2.2f)
   Text("Corner radius  ${radius.toInt()} dp", color=Color.White)
   Slider(value=radius, onValueChange={radius=it}, valueRange=12f..48f)
   Button(onClick = {
    context.getSharedPreferences("frags_widget", Context.MODE_PRIVATE).edit()
     .putInt("tint", android.graphics.Color.rgb((tint.red*255).toInt(), (tint.green*255).toInt(), (tint.blue*255).toInt()))
     .putInt("opacity", (opacity*255).toInt()).apply()
    scope.launch { FragsClockWidget().updateAll(context) }
   }, modifier = Modifier.fillMaxWidth()) { Text("Apply tint + opacity to home-screen widget") }
   Text("MORE WIDGET TYPES — IN DEVELOPMENT", color=Color.White, letterSpacing=1.sp, fontSize=11.sp)
   LazyVerticalGrid(columns=GridCells.Fixed(2), horizontalArrangement=Arrangement.spacedBy(10.dp), verticalArrangement=Arrangement.spacedBy(10.dp)) {
    items(types) { type -> Surface(color=Color(0x332E9DFF), shape=androidx.compose.foundation.shape.RoundedCornerShape(16.dp), modifier=Modifier.fillMaxWidth().height(60.dp)) { Box(contentAlignment=Alignment.CenterStart, modifier=Modifier.padding(14.dp)) { Text(type, color=Color.White) } } }
   }
  }
 }
}

private fun demoBackdrop(context: Context): Bitmap {
 try {
  val wallpaper = WallpaperManager.getInstance(context).drawable ?: throw IllegalStateException("Wallpaper unavailable")
  val width = 900
  val height = 420
  val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
  wallpaper.setBounds(0, 0, width, height)
  wallpaper.draw(AndroidCanvas(bitmap))
  return bitmap
 } catch (_: Exception) { /* Synthetic backdrop fallback when wallpaper access is unavailable. */ }
 val bitmap = Bitmap.createBitmap(900, 420, Bitmap.Config.ARGB_8888)
 val canvas = AndroidCanvas(bitmap)
 val paint = Paint(Paint.ANTI_ALIAS_FLAG)
 paint.shader = LinearGradient(0f, 0f, 900f, 420f, intArrayOf(0xFF09203F.toInt(),0xFF537895.toInt(),0xFF2B5876.toInt(),0xFF4E4376.toInt()), null, Shader.TileMode.CLAMP)
 canvas.drawRect(0f,0f,900f,420f,paint)
 paint.shader = null
 paint.color = 0xFF69D2E7.toInt(); canvas.drawCircle(180f,150f,110f,paint)
 paint.color = 0xFFB36AE2.toInt(); canvas.drawCircle(650f,250f,160f,paint)
 paint.color = 0xFFFFC371.toInt(); canvas.drawCircle(470f,80f,70f,paint)
 return bitmap
}
