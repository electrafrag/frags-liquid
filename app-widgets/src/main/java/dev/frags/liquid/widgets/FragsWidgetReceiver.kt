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

class FragsWidgetReceiver : GlanceAppWidgetReceiver() {
 override val glanceAppWidget: GlanceAppWidget = FragsClockWidget()
}
class FragsClockWidget : GlanceAppWidget() {
 override suspend fun provideGlance(context: android.content.Context, id: GlanceId) {
  provideContent {
   Box(GlanceModifier.fillMaxSize().background(ColorProvider(android.graphics.Color.argb(215,12,31,52))).padding(16.dp)) {
    Column {
     Text("09:41", style=TextStyle(color=ColorProvider(android.graphics.Color.WHITE),fontSize=32.sp))
     Text("FRAGS LIQUID", style=TextStyle(color=ColorProvider(android.graphics.Color.LTGRAY),fontSize=10.sp))
    }
   }
  }
 }
}
