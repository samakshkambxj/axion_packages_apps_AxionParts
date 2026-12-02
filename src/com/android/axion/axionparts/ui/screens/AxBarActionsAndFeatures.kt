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

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.android.axion.axionparts.R
import com.android.axion.compose.preferences.PreferenceGroup
import com.android.axion.compose.preferences.SystemSettingSwitch
import com.android.internal.util.axbar.AxBarSettings

private data class AxBarGesture(
    val key: String,
    val titleRes: Int,
    val defaultAction: String,
)

private data class AxBarFeature(val name: String, val titleRes: Int)

private val AXBAR_GESTURES =
    listOf(
        AxBarGesture("gesture_tap", R.string.axbar_tap, "expand"),
        AxBarGesture("gesture_double_tap", R.string.axbar_double_tap, "none"),
        AxBarGesture("gesture_long_press", R.string.axbar_long_press, "open_app"),
        AxBarGesture("gesture_swipe_left", R.string.axbar_swipe_left, "next_card"),
        AxBarGesture("gesture_swipe_right", R.string.axbar_swipe_right, "previous_card"),
        AxBarGesture("gesture_swipe_up", R.string.axbar_swipe_up, "expand"),
        AxBarGesture("gesture_swipe_down", R.string.axbar_swipe_down, "notifications"),
    )

private val AXBAR_FEATURES =
    listOf(
        AxBarFeature("media_controls", R.string.axbar_feature_media_controls),
        AxBarFeature("notifications", R.string.axbar_feature_notifications),
        AxBarFeature("calls", R.string.axbar_feature_calls),
        AxBarFeature("battery", R.string.axbar_feature_battery),
        AxBarFeature("bluetooth", R.string.axbar_feature_bluetooth),
        AxBarFeature("timer", R.string.axbar_feature_timer),
        AxBarFeature("stopwatch", R.string.axbar_feature_stopwatch),
        AxBarFeature("alarms", R.string.axbar_feature_alarms),
        AxBarFeature("screen_recording", R.string.axbar_feature_screen_recording),
        AxBarFeature("audio_recording", R.string.axbar_feature_audio_recording),
        AxBarFeature("flashlight", R.string.axbar_feature_flashlight),
        AxBarFeature("ongoing_activities", R.string.axbar_feature_ongoing_activities),
        AxBarFeature("hotspot", R.string.axbar_feature_hotspot),
        AxBarFeature("vpn", R.string.axbar_feature_vpn),
        AxBarFeature("ringer", R.string.axbar_feature_ringer),
        AxBarFeature("now_playing", R.string.axbar_feature_now_playing),
        AxBarFeature("live_scores", R.string.axbar_feature_live_scores),
        AxBarFeature("unlock", R.string.axbar_feature_unlock),
        AxBarFeature("lyrics", R.string.axbar_lyrics),
    )

@Composable
internal fun AxBarGesturesPage(editor: AxBarEditorState) {
    val options = axBarGestureOptions(editor)
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_gesture_actions)) {
            AXBAR_GESTURES.forEach { gesture ->
                item {
                    AxBarTextOption(
                        editor = editor,
                        key = gesture.key,
                        defaultValue = gesture.defaultAction,
                        title = stringResource(gesture.titleRes),
                        options = options,
                    )
                }
            }
        }
    }
}

@Composable
private fun axBarGestureOptions(editor: AxBarEditorState): List<Pair<String, String>> {
    val options =
        mutableListOf(
            "none" to stringResource(R.string.axbar_action_none),
            "expand" to stringResource(R.string.axbar_action_expand),
            "open_app" to stringResource(R.string.axbar_action_open_app),
            "next_card" to stringResource(R.string.axbar_action_next_card),
            "previous_card" to stringResource(R.string.axbar_action_previous_card),
            "play_pause" to stringResource(R.string.axbar_action_play_pause),
            "next_track" to stringResource(R.string.axbar_action_next_track),
            "previous_track" to stringResource(R.string.axbar_action_previous_track),
            "flashlight" to stringResource(R.string.axbar_action_flashlight),
            "notifications" to stringResource(R.string.axbar_action_notifications),
            "quick_settings" to stringResource(R.string.axbar_action_quick_settings),
            "home" to stringResource(R.string.axbar_action_home),
            "back" to stringResource(R.string.back),
            "recents" to stringResource(R.string.axbar_action_recents),
            "lock" to stringResource(R.string.axbar_action_lock),
            "screenshot" to stringResource(R.string.axbar_action_screenshot),
            "settings" to stringResource(R.string.settings),
            "brightness_settings" to stringResource(R.string.axbar_action_brightness_settings),
            "volume_settings" to stringResource(R.string.axbar_action_volume_settings),
            "bluetooth_settings" to stringResource(R.string.axbar_action_bluetooth_settings),
            "wifi_settings" to stringResource(R.string.axbar_action_wifi_settings),
            "internet_settings" to stringResource(R.string.axbar_action_internet_settings),
            "location_settings" to stringResource(R.string.axbar_action_location_settings),
            "mute" to stringResource(R.string.axbar_action_mute),
            "auto_brightness" to stringResource(R.string.axbar_action_auto_brightness),
        )
    editor.settings.cards.forEach { card ->
        val title = card.title.ifBlank { card.type.replaceFirstChar { it.uppercase() } }
        options += "card:${card.id}" to stringResource(R.string.axbar_action_open_card, title)
    }
    return options
}

@Composable
internal fun AxBarFeaturesPage() {
    AxBarPage {
        PreferenceGroup(title = stringResource(R.string.axbar_feature_events)) {
            AXBAR_FEATURES.forEach { feature ->
                val key = AXBAR_SYSTEM_PREFIX + feature.name
                item {
                    SystemSettingSwitch(
                        settingKey = key,
                        title = stringResource(feature.titleRes),
                        defaultValue = AxBarEditorState.systemDefault(key) != 0,
                    )
                }
            }
        }

        PreferenceGroup(title = stringResource(R.string.axbar_additional_behavior)) {
            item {
                SystemSettingSwitch(
                    settingKey = AxBarSettings.ALTERNATIVE_FLASHLIGHT,
                    title = stringResource(R.string.axbar_alternative_flashlight),
                    summary = stringResource(R.string.axbar_alternative_flashlight_summary),
                    defaultValue =
                        AxBarEditorState.systemDefault(AxBarSettings.ALTERNATIVE_FLASHLIGHT) != 0,
                )
            }
        }
    }
}
