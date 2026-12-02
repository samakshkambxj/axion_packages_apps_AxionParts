/*
 * Copyright (C) 2026 AxionOS Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.axion.axionparts.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.axion.axionparts.R
import com.android.axion.compose.preferences.ClickablePreference
import com.android.axion.compose.preferences.ListPreference
import com.android.axion.compose.preferences.PreferenceGroup
import com.android.axion.compose.preferences.SliderPreference
import com.android.axion.compose.preferences.SwitchPreference
import com.android.axion.compose.preferences.SystemSettingSwitch
import kotlin.math.roundToInt

private enum class AxBarSection {
    MAIN,
    APPEARANCE,
    COLORS,
    MOTION,
    MEDIA,
    GESTURES,
    CARDS,
    FEATURES,
}

@Composable
fun AxBarContent(modifier: Modifier = Modifier, onBackClick: () -> Unit) {
    val context = LocalContext.current
    val editor = remember(context) { AxBarEditorState(context.contentResolver) }
    var section by rememberSaveable { mutableStateOf(AxBarSection.MAIN) }

    val handleBack = {
        if (section == AxBarSection.MAIN) onBackClick() else section = AxBarSection.MAIN
    }
    BackHandler(onBack = handleBack)

    Column(modifier = modifier.fillMaxSize()) {
        if (section != AxBarSection.MAIN) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = handleBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.axbar_back_to_main),
                    )
                }
                Text(
                    text = stringResource(section.titleRes()),
                    style = MaterialTheme.typography.titleLarge,
                )
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            key(editor.revision) {
                when (section) {
                    AxBarSection.MAIN ->
                        AxBarMainPage(editor = editor, onNavigate = { section = it })
                    AxBarSection.APPEARANCE -> AxBarAppearancePage(editor)
                    AxBarSection.COLORS -> AxBarColorsPage(editor)
                    AxBarSection.MOTION -> AxBarMotionPage(editor)
                    AxBarSection.MEDIA -> AxBarMediaPage(editor)
                    AxBarSection.GESTURES -> AxBarGesturesPage(editor)
                    AxBarSection.CARDS -> AxBarCardsPage(editor)
                    AxBarSection.FEATURES -> AxBarFeaturesPage()
                }
            }
        }
    }
}

@Composable
private fun AxBarSection.titleRes(): Int =
    when (this) {
        AxBarSection.MAIN -> R.string.axbar_title
        AxBarSection.APPEARANCE -> R.string.axbar_appearance
        AxBarSection.COLORS -> R.string.axbar_colors
        AxBarSection.MOTION -> R.string.axbar_motion
        AxBarSection.MEDIA -> R.string.axbar_media
        AxBarSection.GESTURES -> R.string.axbar_gestures
        AxBarSection.CARDS -> R.string.axbar_cards
        AxBarSection.FEATURES -> R.string.axbar_features
    }

@Composable
private fun AxBarMainPage(
    editor: AxBarEditorState,
    onNavigate: (AxBarSection) -> Unit,
) {
    var showReset by remember { mutableStateOf(false) }
    val categories =
        listOf(
            Triple(
                AxBarSection.APPEARANCE,
                R.string.axbar_appearance,
                R.string.axbar_appearance_summary,
            ),
            Triple(AxBarSection.COLORS, R.string.axbar_colors, R.string.axbar_colors_summary),
            Triple(AxBarSection.MOTION, R.string.axbar_motion, R.string.axbar_motion_summary),
            Triple(AxBarSection.MEDIA, R.string.axbar_media, R.string.axbar_media_summary),
            Triple(
                AxBarSection.GESTURES,
                R.string.axbar_gestures,
                R.string.axbar_gestures_summary,
            ),
            Triple(AxBarSection.CARDS, R.string.axbar_cards, R.string.axbar_cards_summary),
            Triple(
                AxBarSection.FEATURES,
                R.string.axbar_features,
                R.string.axbar_features_summary,
            ),
        )

    AxBarPage {
        PreferenceGroup {
            item {
                SystemSettingSwitch(
                    settingKey = AXBAR_MASTER_KEY,
                    title = stringResource(R.string.axbar_enable),
                    summary = stringResource(R.string.axbar_enable_summary),
                    defaultValue = false,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_customize)) {
            categories.forEach { (destination, title, summary) ->
                item {
                    ClickablePreference(
                        title = stringResource(title),
                        summary = stringResource(summary),
                        onClick = { onNavigate(destination) },
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_behavior)) {
            item {
                SystemSettingSwitch(
                    settingKey = AXBAR_SYSTEM_PREFIX + "lockscreen",
                    title = stringResource(R.string.axbar_lockscreen),
                    summary = stringResource(R.string.axbar_lockscreen_summary),
                    defaultValue = false,
                )
            }
            item {
                SystemSettingSwitch(
                    settingKey = AXBAR_SYSTEM_PREFIX + "disable_in_landscape",
                    title = stringResource(R.string.axbar_disable_landscape),
                    summary = stringResource(R.string.axbar_disable_landscape_summary),
                    defaultValue = false,
                )
            }
            item {
                SystemSettingSwitch(
                    settingKey =
                        AXBAR_SYSTEM_PREFIX + "hide_notification_content_on_lockscreen",
                    title = stringResource(R.string.axbar_hide_notification_content),
                    summary = stringResource(R.string.axbar_hide_notification_content_summary),
                    defaultValue = true,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup {
            item {
                ClickablePreference(
                    title = stringResource(R.string.axbar_reset),
                    summary = stringResource(R.string.axbar_reset_summary),
                    onClick = { showReset = true },
                )
            }
        }
    }

    if (showReset) {
        AlertDialog(
            onDismissRequest = { showReset = false },
            title = { Text(stringResource(R.string.axbar_reset_title)) },
            text = { Text(stringResource(R.string.axbar_reset_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        editor.reset()
                        showReset = false
                    }
                ) {
                    Text(stringResource(R.string.axbar_reset_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showReset = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }
}

@Composable
internal fun AxBarPage(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(8.dp))
        content()
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
internal fun AxBarOption(
    editor: AxBarEditorState,
    key: String,
    defaultValue: Int,
    title: String,
    options: List<Pair<String, String>>,
    summary: String? = null,
    enabled: Boolean = true,
) {
    ListPreference(
        title = title,
        summary = summary,
        options = options,
        value = editor.settings.integer(key, defaultValue, Int.MIN_VALUE, Int.MAX_VALUE).toString(),
        onValueChange = { value -> value.toIntOrNull()?.let { editor.update(key, it) } },
        enabled = enabled,
    )
}

@Composable
internal fun AxBarTextOption(
    editor: AxBarEditorState,
    key: String,
    defaultValue: String,
    title: String,
    options: List<Pair<String, String>>,
    summary: String? = null,
) {
    ListPreference(
        title = title,
        summary = summary,
        options = options,
        value = editor.settings.text(key, defaultValue),
        onValueChange = { editor.update(key, it) },
    )
}

@Composable
internal fun AxBarToggle(
    editor: AxBarEditorState,
    key: String,
    defaultValue: Boolean,
    title: String,
    summary: String? = null,
    enabled: Boolean = true,
) {
    SwitchPreference(
        title = title,
        summary = summary,
        checked = editor.settings.enabled(key, defaultValue),
        onCheckedChange = { editor.update(key, it) },
        enabled = enabled,
    )
}

@Composable
internal fun AxBarSlider(
    editor: AxBarEditorState,
    key: String,
    defaultValue: Int,
    min: Int,
    max: Int,
    title: String,
    summary: String = "",
    unit: String = "",
    interval: Int = 1,
    enabled: Boolean = true,
) {
    AxBarValueSlider(
        title = title,
        summary = summary,
        value = editor.settings.integer(key, defaultValue, min, max),
        min = min,
        max = max,
        unit = unit,
        interval = interval,
        enabled = enabled,
        onCommit = { editor.update(key, it) },
    )
}

@Composable
internal fun AxBarValueSlider(
    title: String,
    summary: String,
    value: Int,
    min: Int,
    max: Int,
    unit: String = "",
    interval: Int = 1,
    enabled: Boolean = true,
    onCommit: (Int) -> Unit,
) {
    var current by remember(value) { mutableFloatStateOf(value.toFloat()) }
    val displayValue = current.roundToInt()
    SliderPreference(
        title = title,
        summary = summary,
        value = current,
        onValueChange = { newValue ->
            current =
                (((newValue - min) / interval).roundToInt() * interval + min)
                    .coerceIn(min, max)
                    .toFloat()
        },
        onValueChangeFinished = { onCommit(current.roundToInt()) },
        valueRange = min.toFloat()..max.toFloat(),
        displayValue =
            when (unit) {
                "%" -> "$displayValue%"
                "" -> displayValue.toString()
                else -> "$displayValue $unit"
            },
        enabled = enabled,
    )
}

@Composable
internal fun AxBarTextPreference(
    title: String,
    label: String,
    value: String,
    emptySummary: String,
    onConfirm: (String) -> Unit,
) {
    var showDialog by remember { mutableStateOf(false) }
    ClickablePreference(
        title = title,
        summary = value.ifBlank { emptySummary },
        onClick = { showDialog = true },
    )
    if (showDialog) {
        AxBarTextDialog(
            title = title,
            label = label,
            initialValue = value,
            onDismiss = { showDialog = false },
            onConfirm = {
                onConfirm(it)
                true
            },
        )
    }
}

@Composable
internal fun AxBarTextDialog(
    title: String,
    label: String,
    initialValue: String,
    onDismiss: () -> Unit,
    invalidText: String? = null,
    onConfirm: (String) -> Boolean,
) {
    var value by remember { mutableStateOf(initialValue) }
    var invalid by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                OutlinedTextField(
                    value = value,
                    onValueChange = {
                        value = it
                        invalid = false
                    },
                    label = { Text(label) },
                    isError = invalid,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (invalid && invalidText != null) {
                    Text(
                        text = invalidText,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp),
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (onConfirm(value)) onDismiss() else invalid = true
                }
            ) {
                Text(stringResource(R.string.save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) }
        },
    )
}

@Composable
internal fun axBarOptions(vararg options: Pair<Int, Int>): List<Pair<String, String>> =
    options.map { (value, label) -> value.toString() to stringResource(label) }
