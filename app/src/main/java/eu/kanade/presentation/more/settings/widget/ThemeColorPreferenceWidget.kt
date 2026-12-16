package eu.kanade.presentation.more.settings.widget

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource

/** Preference row showing the custom theme colour; tapping it opens a colour picker. */
@Composable
internal fun ThemeColorPreferenceWidget(
    title: String,
    color: Int,
    onColorSelected: (Int) -> Unit,
) {
    var showDialog by rememberSaveable { mutableStateOf(false) }

    TextPreferenceWidget(
        title = title,
        subtitle = color.toHexString(),
        widget = {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(color))
                    .border(2.dp, MaterialTheme.colorScheme.outline, CircleShape),
            )
        },
        onPreferenceClick = { showDialog = true },
    )

    if (showDialog) {
        ThemeColorPickerDialog(
            initialColor = color,
            onDismissRequest = { showDialog = false },
            onConfirm = {
                showDialog = false
                onColorSelected(it)
            },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThemeColorPickerDialog(
    initialColor: Int,
    onDismissRequest: () -> Unit,
    onConfirm: (Int) -> Unit,
) {
    val initialHsv = remember(initialColor) { initialColor.toHsv() }
    var hue by remember { mutableFloatStateOf(initialHsv[0]) }
    var saturation by remember { mutableFloatStateOf(initialHsv[1]) }
    var value by remember { mutableFloatStateOf(initialHsv[2]) }
    var hexInput by remember { mutableStateOf(initialColor.toHexString()) }

    val pickedColor = Color.hsv(hue, saturation, value)
    val previewColor by animateColorAsState(targetValue = pickedColor, label = "pickedColor")

    fun selectColor(color: Int) {
        val hsv = color.toHsv()
        hue = hsv[0]
        saturation = hsv[1]
        value = hsv[2]
        hexInput = color.toHexString()
    }

    fun onSliderMoved() {
        hexInput = Color.hsv(hue, saturation, value).toArgb().toHexString()
    }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(text = stringResource(MR.strings.pref_custom_theme_color)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(previewColor),
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    PresetColors.forEach { preset ->
                        val presetArgb = preset.toArgb()
                        val isSelected = presetArgb == pickedColor.toArgb()
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(preset)
                                .border(
                                    width = if (isSelected) 3.dp else 1.dp,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onSurface
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant
                                    },
                                    shape = CircleShape,
                                )
                                .clickable { selectColor(presetArgb) },
                        )
                    }
                }

                Text(
                    text = stringResource(MR.strings.color_picker_hue),
                    style = MaterialTheme.typography.labelLarge,
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(HueSpectrum)),
                )
                Slider(
                    value = hue,
                    onValueChange = {
                        hue = it
                        onSliderMoved()
                    },
                    valueRange = 0f..360f,
                    colors = SliderDefaults.colors(thumbColor = Color.hsv(hue, 1f, 1f)),
                )

                Text(
                    text = stringResource(MR.strings.color_picker_saturation),
                    style = MaterialTheme.typography.labelLarge,
                )
                Slider(
                    value = saturation,
                    onValueChange = {
                        saturation = it
                        onSliderMoved()
                    },
                )

                Text(
                    text = stringResource(MR.strings.color_picker_brightness),
                    style = MaterialTheme.typography.labelLarge,
                )
                Slider(
                    value = value,
                    onValueChange = {
                        value = it
                        onSliderMoved()
                    },
                )

                OutlinedTextField(
                    value = hexInput,
                    onValueChange = { input ->
                        hexInput = input
                        input.parseHexColor()?.let { parsed ->
                            val hsv = parsed.toHsv()
                            hue = hsv[0]
                            saturation = hsv[1]
                            value = hsv[2]
                        }
                    },
                    label = { Text(text = stringResource(MR.strings.color_picker_hex)) },
                    isError = hexInput.parseHexColor() == null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(pickedColor.toArgb()) }) {
                Text(text = stringResource(MR.strings.action_ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(text = stringResource(MR.strings.action_cancel))
            }
        },
    )
}

private fun Int.toHsv(): FloatArray {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(this, hsv)
    return hsv
}

private fun Int.toHexString(): String = "#%06X".format(this and 0xFFFFFF)

private fun String.parseHexColor(): Int? {
    val digits = trim().removePrefix("#")
    if (digits.length != 6) return null
    val rgb = digits.toIntOrNull(16) ?: return null
    return rgb or 0xFF000000.toInt()
}

private val HueSpectrum = (0..6).map { Color.hsv(it * 60f % 360f, 1f, 1f) }

private val PresetColors = listOf(
    Color(0xFF6C5CE7),
    Color(0xFF3F51B5),
    Color(0xFF1E88E5),
    Color(0xFF00ACC1),
    Color(0xFF00897B),
    Color(0xFF43A047),
    Color(0xFF7CB342),
    Color(0xFFFDD835),
    Color(0xFFFFA000),
    Color(0xFFF4511E),
    Color(0xFFE53935),
    Color(0xFFD81B60),
    Color(0xFF8E24AA),
    Color(0xFF6D4C41),
    Color(0xFF546E7A),
    Color(0xFF212121),
)
