package playground.agsl

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.tooling.preview.Preview

const val SHAPE_SHADER = """
    uniform float2 resolution;
    half4 main(in float2 fragCoord) {
        return half4(0.0, 0.0, 0.0, 1.0);
    }
"""

@Composable
fun NeonShapeVisuals() {
    var time by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        var startTime = -1L
        while (true) {
            withInfiniteAnimationFrameMillis { frameTimeMillis ->
                if (startTime == -1L) startTime = frameTimeMillis
                time = (frameTimeMillis - startTime) / 1000f
            }
        }
    }

    val shader = remember { RuntimeShader(SHAPE_SHADER) }
    val shaderBrush = remember(shader) { ShaderBrush(shader) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawWithCache {
                shader.setFloatUniform("resolution", size.width, size.height)
                onDrawBehind {
                    drawRect(brush = shaderBrush)
                }
            }
    )
}

@Preview(device = "spec:width=1080px,height=2340px,dpi=480")
@Composable
private fun NeonShapeVisualsPreview() {
    NeonShapeVisuals()
}