package eu.kanade.domain.ui.model

import com.materialkolor.PaletteStyle
import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

enum class ThemePaletteStyle(val titleRes: StringResource, val paletteStyle: PaletteStyle) {
    EXPRESSIVE(MR.strings.palette_style_expressive, PaletteStyle.Expressive),
    TONAL_SPOT(MR.strings.palette_style_tonal_spot, PaletteStyle.TonalSpot),
    VIBRANT(MR.strings.palette_style_vibrant, PaletteStyle.Vibrant),
    FIDELITY(MR.strings.palette_style_fidelity, PaletteStyle.Fidelity),
    CONTENT(MR.strings.palette_style_content, PaletteStyle.Content),
    RAINBOW(MR.strings.palette_style_rainbow, PaletteStyle.Rainbow),
    FRUIT_SALAD(MR.strings.palette_style_fruit_salad, PaletteStyle.FruitSalad),
    NEUTRAL(MR.strings.palette_style_neutral, PaletteStyle.Neutral),
    MONOCHROME(MR.strings.palette_style_monochrome, PaletteStyle.Monochrome),
}
