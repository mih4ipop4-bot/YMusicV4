package io.ymusic.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

/**
 * Shared translucent surface used by the Compose UI on Android and desktop.
 * The layered tint and hairline border create a glass-like treatment without
 * an expensive backdrop blur, keeping scrolling and low-end devices smooth.
 */
@Composable
internal fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(20.dp),
    content: @Composable BoxScope.() -> Unit,
) {
    val palette = DesignColors
    Box(
        modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(palette.GlassHighlight, palette.GlassFill, palette.GlassFill),
                ),
            )
            .border(1.dp, palette.GlassBorder, shape),
        content = content,
    )
}
