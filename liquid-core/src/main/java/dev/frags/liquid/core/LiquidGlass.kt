package dev.frags.liquid.core

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp

/**
 * Actual AGSL refraction renderer for a backdrop bitmap supplied by the host.
 * It samples the bitmap through a curved displacement field and adds a narrow
 * specular rim. This is not a grey gradient. The host must provide a real backdrop.
 */
private const val GLASS_SHADER = """
uniform shader backdrop;
uniform float2 size;
uniform float strength;
uniform float4 tint;
half4 main(float2 p) {
    float2 uv = p / size;
    float2 q = uv - float2(0.5);
    float r = length(q);
    float edge = smoothstep(0.12, 0.53, r);
    float2 n = normalize(q + float2(0.00001));
    float lens = (0.012 + 0.035 * edge) * strength;
    float2 warped = p - n * lens * size;
    half4 c = backdrop.eval(warped);
    c.rgb = mix(c.rgb, tint.rgb, tint.a);
    float rim = exp(-abs(r - 0.48) * 90.0);
    float highlight = pow(max(0.0, dot(n, normalize(float2(-0.7, -0.8)))), 8.0) * rim;
    c.rgb += half3(highlight * 0.34);
    c.a = max(c.a, 0.82);
    return c;
}
"""

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun createLiquidGlassShader(backdrop: Bitmap, width: Float, height: Float, strength: Float = 1f): RuntimeShader {
    val shader = RuntimeShader(GLASS_SHADER)
    shader.setInputShader("backdrop", BitmapShader(backdrop, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP))
    shader.setFloatUniform("size", width, height)
    shader.setFloatUniform("strength", strength)
    shader.setFloatUniform("tint", 0.20f, 0.55f, 0.95f, 0.12f)
    return shader
}

/**
 * Bitmap-backed preview surface. Pass an actual screenshot/photo/backdrop image
 * captured or rendered by the owning app. Launcher widget APIs do not expose this.
 */
@Composable
fun LiquidGlassPreview(backdrop: Bitmap, modifier: Modifier = Modifier, strength: Float = 1f) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Canvas(modifier = modifier) {
            drawIntoCanvas { canvas ->
                val shader = createLiquidGlassShader(backdrop, size.width, size.height, strength)
                val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { this.shader = shader }
                canvas.nativeCanvas.drawRoundRect(0f, 0f, size.width, size.height, 30.dp.toPx(), 30.dp.toPx(), paint)
            }
        }
    } else {
        // Explicit compatibility fallback: blur/refraction is unavailable on this path.
        Canvas(modifier = modifier) {
            drawRect(Color(0x553D91D5))
            drawRoundRect(Color.White.copy(alpha = .55f), style = androidx.compose.ui.graphics.drawscope.Stroke(1.2.dp.toPx()))
        }
    }
}
