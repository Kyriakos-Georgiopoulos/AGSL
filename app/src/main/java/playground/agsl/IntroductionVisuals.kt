package playground.agsl

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


const val INTRO_SHADER = """
    uniform float2 resolution;
    uniform float time;

    half4 main(in float2 fragCoord) {
        vec2 uv = fragCoord.xy / resolution.xy;
        vec3 color = 0.5 + 0.5 * sin(time + uv.xyx + vec3(0.8, 2, 4));
        return half4(color, 1.0);
    }
"""

@Composable
fun IntroductionVisuals() {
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

    val shader = remember { RuntimeShader(INTRO_SHADER) }
    val shaderBrush = remember(shader) { ShaderBrush(shader) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawWithCache {
                shader.setFloatUniform("resolution", size.width, size.height)
                onDrawBehind {
                    shader.setFloatUniform("time", time)
                    drawRect(brush = shaderBrush)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Unlocking the GPU",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "AGSL & Jetpack Compose",
                fontSize = 24.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(device = "spec:width=1080px,height=2340px,dpi=480")
@Composable
private fun IntroductionVisualsPreview() {
    IntroductionVisuals()
}