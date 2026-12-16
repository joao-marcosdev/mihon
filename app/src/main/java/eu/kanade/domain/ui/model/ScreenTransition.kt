package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

enum class ScreenTransition(val titleRes: StringResource) {
    SLIDE(MR.strings.screen_transition_slide),
    FADE(MR.strings.screen_transition_fade),
    ZOOM(MR.strings.screen_transition_zoom),
    NONE(MR.strings.screen_transition_none),
}
