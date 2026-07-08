# Unlocking the GPU: AGSL & Jetpack Compose

Workshop companion for the droidcon talk. Three examples that teach you to write GPU shaders in Jetpack Compose using AGSL — no libraries, no dependencies, just math.

## Examples

**1. Animated Gradient** (`IntroductionVisuals.kt`)
Smooth, animated color gradient using `sin` waves and UV normalization. Demonstrates `RuntimeShader`, `ShaderBrush`, and `drawWithCache`.

**2. Neon Pulsing Ring** (`NeonShapeVisuals.kt`)
A glowing circle that breathes. Built with signed distance fields and inverse-distance glow.

**3. Interactive Spotlight** (`InteractiveSpotlightVisuals.kt`)
Touch an image to reveal color on a grayscale photo. Uses `RenderEffect`, `smoothstep` blending, and luminance-weighted grayscale.

## Branches

| Branch | What's in it |
|--------|-------------|
| `main` | Starter code — shader and Compose wiring removed. Your job is to fill them in. |
| `solutions` | Complete working implementations. |

## Requirements

- Android Studio Ladybug or newer
- Min SDK 33 (Android 13+)
- A device or emulator running API 33+

## How to use

1. Check out `main`
2. Open in Android Studio
3. Work through the examples in order — fill in the empty shaders and wire up the Compose side
4. Check `solutions` if you get stuck