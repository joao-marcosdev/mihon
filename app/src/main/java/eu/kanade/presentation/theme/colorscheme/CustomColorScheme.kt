package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.ktx.DynamicScheme
import com.materialkolor.toColorScheme
import eu.kanade.domain.ui.model.ThemePaletteStyle

/** A full Material palette generated from a colour the user picked. */
internal class CustomColorScheme(seed: Color, style: ThemePaletteStyle) : BaseColorScheme() {
    override val lightScheme = generate(seed, style, dark = false)
    override val darkScheme = generate(seed, style, dark = true)

    private fun generate(seed: Color, style: ThemePaletteStyle, dark: Boolean): ColorScheme {
        return DynamicScheme(
            seedColor = seed,
            isDark = dark,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            style = style.paletteStyle,
        )
            .toColorScheme(isAmoled = false)
    }
}
