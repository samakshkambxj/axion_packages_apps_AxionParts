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

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.axion.axionparts.R
import com.android.axion.compose.preferences.ClickablePreference
import com.android.axion.compose.preferences.PreferenceGroup
import com.android.axion.compose.preferences.SystemSettingSlider
import com.android.axion.compose.preferences.SystemSettingSwitch
import com.android.internal.util.axbar.AxBarSettings

@Composable
internal fun AxBarAppearancePage(editor: AxBarEditorState) {
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_general)) {
            item {
                AxBarOption(
                    editor = editor,
                    key = "theme",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_theme),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_theme_system,
                            1 to R.string.axbar_theme_light,
                            2 to R.string.axbar_theme_dark,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "mini_alignment",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_mini_alignment),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_alignment_center,
                            1 to R.string.axbar_alignment_left,
                            2 to R.string.axbar_alignment_right,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "mini_scale_alignment",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_scale_anchor),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_alignment_center,
                            1 to R.string.axbar_anchor_top,
                            2 to R.string.axbar_anchor_bottom,
                        ),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "mini_scale",
                    defaultValue = 100,
                    min = 70,
                    max = 200,
                    title = stringResource(R.string.axbar_mini_scale),
                    unit = "%",
                )
            }
            item {
                SystemSettingSlider(
                    settingKey = AXBAR_SYSTEM_PREFIX + "width_scale",
                    title = stringResource(R.string.axbar_width_scale),
                    summary = stringResource(R.string.axbar_width_scale_summary),
                    min = 70,
                    max = 140,
                    unit = "%",
                    defaultValue = 100,
                )
            }
            item {
                SystemSettingSlider(
                    settingKey = AXBAR_SYSTEM_PREFIX + "height_scale",
                    title = stringResource(R.string.axbar_height_scale),
                    summary = stringResource(R.string.axbar_height_scale_summary),
                    min = 70,
                    max = 140,
                    unit = "%",
                    defaultValue = 100,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_mini_layout)) {
            item {
                AxBarOption(
                    editor = editor,
                    key = "mini_shape",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_mini_shape),
                    options = axBarShapeOptions(),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "right_shape",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_right_shape),
                    options = axBarShapeOptions(),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "camera_width",
                    defaultValue = 25,
                    min = 0,
                    max = 120,
                    title = stringResource(R.string.axbar_camera_width),
                    unit = "dp",
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "camera_height",
                    defaultValue = 24,
                    min = 8,
                    max = 64,
                    title = stringResource(R.string.axbar_camera_height),
                    unit = "dp",
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "offset_x",
                    defaultValue = 0,
                    min = -200,
                    max = 200,
                    title = stringResource(R.string.axbar_horizontal_offset),
                    unit = "dp",
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "offset_y",
                    defaultValue = 0,
                    min = -24,
                    max = 100,
                    title = stringResource(R.string.axbar_vertical_offset),
                    unit = "dp",
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_expanded_layout)) {
            item {
                AxBarOption(
                    editor = editor,
                    key = "expanded_mode",
                    defaultValue = 1,
                    title = stringResource(R.string.axbar_expanded_mode),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_expanded_replace,
                            1 to R.string.axbar_expanded_below,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "expanded_width",
                    defaultValue = 1,
                    title = stringResource(R.string.axbar_expanded_width),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_width_full,
                            1 to R.string.axbar_width_content,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "expanded_shape",
                    defaultValue = 1,
                    title = stringResource(R.string.axbar_expanded_shape),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_shape_rounded,
                            1 to R.string.axbar_shape_custom_rounded,
                            2 to R.string.axbar_shape_squircle,
                        ),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "custom_radius",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_custom_radius),
                    summary = stringResource(R.string.axbar_custom_radius_summary),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "corner_radius",
                    defaultValue = 42,
                    min = 0,
                    max = 64,
                    title = stringResource(R.string.axbar_corner_radius),
                    unit = "dp",
                    enabled = editor.settings.enabled("custom_radius", true),
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_effects)) {
            item {
                AxBarSlider(
                    editor = editor,
                    key = "outline_width",
                    defaultValue = 10,
                    min = 0,
                    max = 30,
                    title = stringResource(R.string.axbar_outline_width),
                    summary = stringResource(R.string.axbar_outline_width_summary),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "shadow_elevation",
                    defaultValue = 12,
                    min = 0,
                    max = 32,
                    title = stringResource(R.string.axbar_shadow_elevation),
                    unit = "dp",
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "collapsed_opacity",
                    defaultValue = 0,
                    min = 0,
                    max = 100,
                    title = stringResource(R.string.axbar_collapsed_opacity),
                    unit = "%",
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "collapsed_border",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_collapsed_border),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_border_none,
                            1 to R.string.axbar_border_thin,
                            2 to R.string.axbar_border_medium,
                            3 to R.string.axbar_border_thick,
                        ),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "companion",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_companion),
                    summary = stringResource(R.string.axbar_companion_summary),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "always_visible",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_always_visible),
                    summary = stringResource(R.string.axbar_always_visible_summary),
                )
            }
        }
    }
}

@Composable
internal fun AxBarColorsPage(editor: AxBarEditorState) {
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_mini_colors)) {
            item { AxBarPaletteOption(editor, mini = true, dark = false) }
            item { AxBarPaletteOption(editor, mini = true, dark = true) }
            item { AxBarOpacitySlider(editor, mini = true, dark = false) }
            item { AxBarOpacitySlider(editor, mini = true, dark = true) }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_capsule_colors)) {
            item { AxBarPaletteOption(editor, mini = false, dark = false) }
            item { AxBarPaletteOption(editor, mini = false, dark = true) }
            item { AxBarOpacitySlider(editor, mini = false, dark = false) }
            item { AxBarOpacitySlider(editor, mini = false, dark = true) }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_outline_shadow)) {
            item {
                AxBarToggle(
                    editor = editor,
                    key = "outline_day",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_outline_day),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "outline_night",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_outline_night),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "shadow_day",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_shadow_day),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "shadow_night",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_shadow_night),
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(
            title = stringResource(R.string.axbar_custom_colors),
            collapsible = true,
            initiallyExpanded = false,
        ) {
            for (mini in listOf(true, false)) {
                for (dark in listOf(false, true)) {
                    for (foreground in listOf(false, true)) {
                        item {
                            AxBarColorEditor(
                                editor = editor,
                                mini = mini,
                                dark = dark,
                                foreground = foreground,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AxBarPaletteOption(editor: AxBarEditorState, mini: Boolean, dark: Boolean) {
    val key = (if (mini) "mini" else "capsule") + if (dark) "_palette_night" else "_palette_day"
    AxBarOption(
        editor = editor,
        key = key,
        defaultValue = 4,
        title =
            stringResource(
                when {
                    mini && dark -> R.string.axbar_mini_palette_night
                    mini -> R.string.axbar_mini_palette_day
                    dark -> R.string.axbar_capsule_palette_night
                    else -> R.string.axbar_capsule_palette_day
                }
            ),
        options = axBarPaletteOptions(),
    )
}

@Composable
private fun AxBarOpacitySlider(editor: AxBarEditorState, mini: Boolean, dark: Boolean) {
    val key = (if (mini) "mini" else "capsule") + if (dark) "_opacity_night" else "_opacity_day"
    AxBarSlider(
        editor = editor,
        key = key,
        defaultValue = 100,
        min = 10,
        max = 100,
        title =
            stringResource(
                when {
                    mini && dark -> R.string.axbar_mini_opacity_night
                    mini -> R.string.axbar_mini_opacity_day
                    dark -> R.string.axbar_capsule_opacity_night
                    else -> R.string.axbar_capsule_opacity_day
                }
            ),
        unit = "%",
    )
}

@Composable
private fun AxBarColorEditor(
    editor: AxBarEditorState,
    mini: Boolean,
    dark: Boolean,
    foreground: Boolean,
) {
    val prefix = if (mini) "mini" else "capsule"
    val key =
        prefix +
            (if (foreground) "_foreground" else "_background") +
            (if (dark) "_night" else "_day")
    val paletteKey = prefix + (if (dark) "_palette_night" else "_palette_day")
    val fallback = if (foreground) 0xffffffff.toInt() else 0xff000000.toInt()
    val value = editor.settings.integer(key, fallback, Int.MIN_VALUE, Int.MAX_VALUE)
    val title =
        stringResource(
            when {
                mini && dark && foreground -> R.string.axbar_mini_night_foreground
                mini && dark -> R.string.axbar_mini_night_background
                mini && foreground -> R.string.axbar_mini_day_foreground
                mini -> R.string.axbar_mini_day_background
                dark && foreground -> R.string.axbar_capsule_night_foreground
                dark -> R.string.axbar_capsule_night_background
                foreground -> R.string.axbar_capsule_day_foreground
                else -> R.string.axbar_capsule_day_background
            }
        )
    var showDialog by remember { mutableStateOf(false) }

    ClickablePreference(
        title = title,
        summary = formatArgb(value),
        onClick = { showDialog = true },
    )
    if (showDialog) {
        AxBarTextDialog(
            title = title,
            label = stringResource(R.string.axbar_argb_hint),
            initialValue = formatArgb(value),
            invalidText = stringResource(R.string.axbar_argb_invalid),
            onDismiss = { showDialog = false },
            onConfirm = { input ->
                val parsed = parseArgb(input)
                if (parsed == null) {
                    false
                } else {
                    editor.update(key to parsed, paletteKey to 6)
                    true
                }
            },
        )
    }
}

@Composable
internal fun AxBarMotionPage(editor: AxBarEditorState) {
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_animation)) {
            item {
                AxBarOption(
                    editor = editor,
                    key = "animation_style",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_animation_style),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_animation_original,
                            1 to R.string.axbar_animation_modern,
                            2 to R.string.axbar_animation_coloros,
                        ),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "animation_speed",
                    defaultValue = 100,
                    min = 50,
                    max = 200,
                    title = stringResource(R.string.axbar_animation_speed),
                    unit = "%",
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "animation_bounce",
                    defaultValue = 1,
                    title = stringResource(R.string.axbar_animation_bounce),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_bounce_none,
                            1 to R.string.axbar_bounce_subtle,
                            2 to R.string.axbar_bounce_strong,
                        ),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "status_glow",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_status_glow),
                    summary = stringResource(R.string.axbar_status_glow_summary),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "mini_fade",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_mini_fade),
                )
            }
            item {
                SystemSettingSwitch(
                    settingKey = AxBarSettings.ALTERNATIVE_ANIMATION,
                    title = stringResource(R.string.axbar_alternative_animation),
                    summary = stringResource(R.string.axbar_alternative_animation_summary),
                    defaultValue =
                        AxBarEditorState.systemDefault(AxBarSettings.ALTERNATIVE_ANIMATION) != 0,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_feedback)) {
            item {
                AxBarToggle(
                    editor = editor,
                    key = "reduce_motion",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_reduce_motion),
                    summary = stringResource(R.string.axbar_reduce_motion_summary),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "haptics",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_haptics),
                    summary = stringResource(R.string.axbar_haptics_summary),
                )
            }
        }
    }
}

@Composable
internal fun AxBarMediaPage(editor: AxBarEditorState) {
    val customMini = editor.settings.enabled("media_mini_custom", false)
    val hidePaused = editor.settings.enabled("media_hide_paused", false)
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_media_player)) {
            item {
                AxBarOption(
                    editor = editor,
                    key = "media_background",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_media_background),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_media_background_solid,
                            1 to R.string.axbar_media_background_artwork,
                            2 to R.string.axbar_media_background_blurred,
                            3 to R.string.axbar_media_background_waves,
                            4 to R.string.axbar_media_background_gradient,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "artwork_shape",
                    defaultValue = 4,
                    title = stringResource(R.string.axbar_artwork_shape),
                    options = axBarShapeOptions(),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "media_button_shape",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_media_button_shape),
                    options = axBarShapeOptions(),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "player_icon",
                    defaultValue = 0,
                    title = stringResource(R.string.axbar_player_icon),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_player_icon_app,
                            1 to R.string.axbar_player_icon_name,
                            2 to R.string.axbar_player_icon_hidden,
                        ),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_artwork_colors",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_artwork_colors),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_mini_artwork_colors",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_mini_artwork_colors),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "rotate_artwork",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_rotate_artwork),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_slider",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_media_slider),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_haptics",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_media_haptics),
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_media_mini)) {
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_mini",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_show_media_mini),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_mini_custom",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_custom_media_mini),
                    summary = stringResource(R.string.axbar_custom_media_mini_summary),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "media_mini_right",
                    defaultValue = 1,
                    title = stringResource(R.string.axbar_media_right_style),
                    options =
                        axBarOptions(
                            0 to R.string.axbar_player_icon_app,
                            1 to R.string.axbar_equalizer,
                        ),
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "media_mini_left_shape",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_media_left_shape),
                    options = axBarShapeOptions(),
                    enabled = customMini,
                )
            }
            item {
                AxBarOption(
                    editor = editor,
                    key = "media_mini_right_shape",
                    defaultValue = 2,
                    title = stringResource(R.string.axbar_media_right_shape),
                    options = axBarShapeOptions(),
                    enabled = customMini,
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "equalizer",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_equalizer),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_thin_border",
                    defaultValue = true,
                    title = stringResource(R.string.axbar_media_thin_border),
                )
            }
            item {
                AxBarToggle(
                    editor = editor,
                    key = "media_hide_paused",
                    defaultValue = false,
                    title = stringResource(R.string.axbar_hide_paused),
                )
            }
            item {
                AxBarSlider(
                    editor = editor,
                    key = "media_hide_delay",
                    defaultValue = 0,
                    min = 0,
                    max = 300,
                    title = stringResource(R.string.axbar_hide_paused_delay),
                    unit = "s",
                    enabled = hidePaused,
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        PreferenceGroup(title = stringResource(R.string.axbar_media_features)) {
            item {
                SystemSettingSwitch(
                    settingKey = AXBAR_SYSTEM_PREFIX + "lyrics",
                    title = stringResource(R.string.axbar_lyrics),
                    summary = stringResource(R.string.axbar_lyrics_summary),
                    defaultValue =
                        AxBarEditorState.systemDefault(AXBAR_SYSTEM_PREFIX + "lyrics") != 0,
                )
            }
            item {
                SystemSettingSwitch(
                    settingKey = AxBarSettings.ALTERNATIVE_MEDIA,
                    title = stringResource(R.string.axbar_alternative_media),
                    summary = stringResource(R.string.axbar_alternative_media_summary),
                    defaultValue =
                        AxBarEditorState.systemDefault(AxBarSettings.ALTERNATIVE_MEDIA) != 0,
                )
            }
            item {
                SystemSettingSwitch(
                    settingKey = AXBAR_SYSTEM_PREFIX + "redesigned_media",
                    title = stringResource(R.string.axbar_redesigned_media),
                    summary = stringResource(R.string.axbar_redesigned_media_summary),
                    defaultValue =
                        AxBarEditorState.systemDefault(AXBAR_SYSTEM_PREFIX + "redesigned_media") !=
                            0,
                )
            }
        }
    }
}

@Composable
internal fun axBarShapeOptions(): List<Pair<String, String>> =
    listOf(
        R.string.axbar_shape_square,
        R.string.axbar_shape_system,
        R.string.axbar_shape_circle,
        R.string.axbar_shape_star,
        R.string.axbar_shape_rounded_square,
        R.string.axbar_shape_soft_square,
        R.string.axbar_shape_hexagon,
        R.string.axbar_shape_four_point_star,
        R.string.axbar_shape_rounded_diamond,
        R.string.axbar_shape_rounded_triangle,
        R.string.axbar_shape_triangle,
        R.string.axbar_shape_rectangle,
        R.string.axbar_shape_arrow,
        R.string.axbar_shape_sunny,
        R.string.axbar_shape_very_sunny,
        R.string.axbar_shape_diamond,
        R.string.axbar_shape_pentagon,
        R.string.axbar_shape_semicircle,
        R.string.axbar_shape_arch,
        R.string.axbar_shape_ghost,
        R.string.axbar_shape_pill,
        R.string.axbar_shape_burst,
        R.string.axbar_shape_soft_burst,
        R.string.axbar_shape_clover_eight,
        R.string.axbar_shape_clover_four,
        R.string.axbar_shape_flower,
        R.string.axbar_shape_clam,
        R.string.axbar_shape_cookie,
        R.string.axbar_shape_fan,
        R.string.axbar_shape_pixel_circle,
        R.string.axbar_shape_bun,
        R.string.axbar_shape_heart,
    ).mapIndexed { index, label -> index.toString() to stringResource(label) }

@Composable
private fun axBarPaletteOptions(): List<Pair<String, String>> =
    listOf(
        R.string.axbar_palette_dynamic,
        R.string.axbar_palette_primary_container,
        R.string.axbar_palette_secondary_container,
        R.string.axbar_palette_tertiary_container,
        R.string.axbar_palette_black,
        R.string.axbar_palette_primary,
        R.string.axbar_palette_custom,
        R.string.axbar_palette_light_surface,
        R.string.axbar_palette_dark_surface,
        R.string.axbar_palette_light_primary_container,
        R.string.axbar_palette_dark_primary_container,
        R.string.axbar_palette_light_secondary_container,
        R.string.axbar_palette_dark_secondary_container,
        R.string.axbar_palette_light_tertiary_container,
        R.string.axbar_palette_dark_tertiary_container,
        R.string.axbar_palette_light_primary,
        R.string.axbar_palette_dark_primary,
        R.string.axbar_palette_tertiary,
        R.string.axbar_palette_light_tertiary,
        R.string.axbar_palette_dark_tertiary,
        R.string.axbar_palette_tonal_surface,
    ).mapIndexed { index, label -> index.toString() to stringResource(label) }

private fun formatArgb(value: Int): String = String.format("#%08X", value)

private fun parseArgb(input: String): Int? {
    val hex = input.trim().removePrefix("#")
    if (hex.length != 8) return null
    return hex.toLongOrNull(16)?.takeIf { it <= 0xffffffffL }?.toInt()
}
