package eu.kanade.presentation.util

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import eu.kanade.domain.ui.model.ScreenTransition
import soup.compose.material.motion.animation.materialFadeThroughIn
import soup.compose.material.motion.animation.materialFadeThroughOut
import soup.compose.material.motion.animation.materialSharedAxisX
import soup.compose.material.motion.animation.materialSharedAxisZ

/** The animation played when opening ([forward]) or leaving a screen. */
fun ScreenTransition.toContentTransform(forward: Boolean, slideDistance: Int): ContentTransform {
    return when (this) {
        ScreenTransition.SLIDE -> materialSharedAxisX(forward = forward, slideDistance = slideDistance)
        ScreenTransition.FADE -> materialFadeThroughIn() togetherWith materialFadeThroughOut()
        ScreenTransition.ZOOM -> materialSharedAxisZ(forward = forward)
        ScreenTransition.NONE -> EnterTransition.None togetherWith ExitTransition.None
    }
}
