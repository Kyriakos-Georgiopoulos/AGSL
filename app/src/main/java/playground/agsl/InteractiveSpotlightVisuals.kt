package playground.agsl

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

const val SPOTLIGHT_SHADER = """
    uniform shader contents;
    uniform float2 touch;
    half4 main(in float2 fragCoord) {
        half4 initialColor = contents.eval(fragCoord);
        float luminosoty = dot(initialColor.rgb, half3(0.299, 0.587, 0.114));
        half3 gray = half3(luminosoty);
        float dist = distance(fragCoord, touch);
        float spotlight = 1.0 - smoothstep(100, 200, dist);
        half3 finalColor = mix(gray, initialColor.rgb, spotlight);
        return half4(finalColor, initialColor.a);
    }
"""

@Composable
fun InteractiveSpotlightVisuals() {
    var touchX by remember { mutableFloatStateOf(-1000f) }
    var touchY by remember { mutableFloatStateOf(-1000f) }

    val shader = remember { RuntimeShader(SPOTLIGHT_SHADER) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.android_23),
            contentDescription = "Spotlight Image",
            modifier =
                Modifier
                    .padding(32.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .pointerInput(Unit) {
                        awaitPointerEventScope {
                            while (true) {
                                val event = awaitPointerEvent()
                                val position = event.changes.first().position
                                touchX = position.x
                                touchY = position.y
                            }
                        }
                    }.graphicsLayer {
                        shader.setFloatUniform("touch", touchX, touchY)
                        renderEffect =
                            RenderEffect
                                .createRuntimeShaderEffect(shader, "contents")
                                .asComposeRenderEffect()
                    },
        )
    }
}

@Preview(device = "spec:width=1080px,height=2340px,dpi=480")
@Composable
private fun InteractiveSpotlightVisualsPreview() {
    InteractiveSpotlightVisuals()
}