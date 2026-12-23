package dev.frags.liquid.widgets

import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class FragsWidgetReceiver : GlanceAppWidgetReceiver() {
 override val glanceAppWidget: GlanceAppWidget = FragsClockWidget()
}
class FragsClockWidget : GlanceAppWidget() {
 override suspend fun provideGlance(context: android.content.Context, id: GlanceId) {
  val prefs = context.getSharedPreferences("frags_widget", android.content.Context.MODE_PRIVATE)
  val tint = prefs.getInt("tint", android.graphics.Color.rgb(45, 140, 220))
  val opacity = prefs.getInt("opacity", 215).coerceIn(25, 255)
  val surface = android.graphics.Color.argb(opacity, android.graphics.Color.red(tint), android.graphics.Color.green(tint), android.graphics.Color.blue(tint))
  val time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))
  val date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, d MMM"))
  provideContent {
   Box(GlanceModifier.fillMaxSize().background(ColorProvider(surface)).padding(16.dp)) {
    Column {
     Text(time, style=TextStyle(color=ColorProvider(android.graphics.Color.WHITE),fontSize=32.sp))
     Text(date.uppercase(), style=TextStyle(color=ColorProvider(android.graphics.Color.LTGRAY),fontSize=11.sp))
     Text("FRAGS LIQUID", style=TextStyle(color=ColorProvider(android.graphics.Color.WHITE),fontSize=9.sp))
    }
   }
  }
 }
}
