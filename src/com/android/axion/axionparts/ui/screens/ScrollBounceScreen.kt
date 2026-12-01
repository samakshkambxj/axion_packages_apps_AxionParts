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

import android.provider.Settings
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.axion.axionparts.R
import com.android.axion.compose.preferences.PreferenceGroup
import com.android.axion.compose.preferences.SliderPreference
import com.android.axion.compose.preferences.SwitchPreference
import kotlin.math.roundToInt

private const val KEY_SPRING_SCROLL = "settings_spring_scroll"
private const val KEY_SCROLL_STIFFNESS = "settings_scroll_stiffness"
private const val KEY_SCROLL_DAMPING = "settings_scroll_damping"
private const val KEY_SCROLL_STRETCH = "settings_scroll_stretch"
private const val KEY_SCROLL_VELOCITY = "settings_scroll_velocity"

private const val DEFAULT_SPRING_SCROLL = 1
private const val DEFAULT_STIFFNESS = 200
private const val DEFAULT_DAMPING = 50
private const val DEFAULT_STRETCH = 15
private const val DEFAULT_VELOCITY = 25

private const val MIN_STIFFNESS = 50
private const val MAX_STIFFNESS = 1000
private const val STIFFNESS_STEP = 50

private const val MIN_DAMPING = 20
private const val MAX_DAMPING = 100
private const val DAMPING_STEP = 5

private const val MIN_STRETCH = 5
private const val MAX_STRETCH = 30
private const val STRETCH_STEP = 1

private const val MIN_VELOCITY = 0
private const val MAX_VELOCITY = 100
private const val VELOCITY_STEP = 5

@Composable
fun ScrollBounceContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val resolver = context.contentResolver

    fun readInt(key: String, default: Int, min: Int, max: Int): Int =
        Settings.System.getInt(resolver, key, default).coerceIn(min, max)

    fun writeInt(key: String, value: Int) {
        Settings.System.putInt(resolver, key, value)
    }

    var springScroll by remember {
        mutableStateOf(
            Settings.System.getInt(resolver, KEY_SPRING_SCROLL, DEFAULT_SPRING_SCROLL) != 0
        )
    }
    var stiffness by remember {
        mutableStateOf(
            readInt(KEY_SCROLL_STIFFNESS, DEFAULT_STIFFNESS, MIN_STIFFNESS, MAX_STIFFNESS).toFloat()
        )
    }
    var damping by remember {
        mutableStateOf(
            readInt(KEY_SCROLL_DAMPING, DEFAULT_DAMPING, MIN_DAMPING, MAX_DAMPING).toFloat()
        )
    }
    var stretch by remember {
        mutableStateOf(
            readInt(KEY_SCROLL_STRETCH, DEFAULT_STRETCH, MIN_STRETCH, MAX_STRETCH).toFloat()
        )
    }
    var velocity by remember {
        mutableStateOf(
            readInt(KEY_SCROLL_VELOCITY, DEFAULT_VELOCITY, MIN_VELOCITY, MAX_VELOCITY).toFloat()
        )
    }

    Column(
        modifier =
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        PreferenceGroup(title = stringResource(R.string.scroll_bounce_spring)) {
            item {
                SwitchPreference(
                    title = stringResource(R.string.scroll_bounce_enabled),
                    summary = stringResource(R.string.scroll_bounce_enabled_summary),
                    checked = springScroll,
                    onCheckedChange = { enabled ->
                        springScroll = enabled
                        writeInt(KEY_SPRING_SCROLL, if (enabled) 1 else 0)
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        PreferenceGroup(title = stringResource(R.string.scroll_bounce_tuning)) {
            item {
                SliderPreference(
                    title = stringResource(R.string.scroll_bounce_stiffness),
                    summary = stringResource(R.string.scroll_bounce_stiffness_summary),
                    value = stiffness,
                    onValueChange = { stiffness = it },
                    onValueChangeFinished = {
                        writeInt(KEY_SCROLL_STIFFNESS, stiffness.roundToInt())
                    },
                    valueRange = MIN_STIFFNESS.toFloat()..MAX_STIFFNESS.toFloat(),
                    steps = (MAX_STIFFNESS - MIN_STIFFNESS) / STIFFNESS_STEP - 1,
                    displayValue = stiffness.roundToInt().toString(),
                    enabled = springScroll,
                    onReset = {
                        stiffness = DEFAULT_STIFFNESS.toFloat()
                        writeInt(KEY_SCROLL_STIFFNESS, DEFAULT_STIFFNESS)
                    },
                )
            }
            item {
                SliderPreference(
                    title = stringResource(R.string.scroll_bounce_damping),
                    summary = stringResource(R.string.scroll_bounce_damping_summary),
                    value = damping,
                    onValueChange = { damping = it },
                    onValueChangeFinished = {
                        writeInt(KEY_SCROLL_DAMPING, damping.roundToInt())
                    },
                    valueRange = MIN_DAMPING.toFloat()..MAX_DAMPING.toFloat(),
                    steps = (MAX_DAMPING - MIN_DAMPING) / DAMPING_STEP - 1,
                    displayValue = "${damping.roundToInt()}%",
                    enabled = springScroll,
                    onReset = {
                        damping = DEFAULT_DAMPING.toFloat()
                        writeInt(KEY_SCROLL_DAMPING, DEFAULT_DAMPING)
                    },
                )
            }
            item {
                SliderPreference(
                    title = stringResource(R.string.scroll_bounce_stretch),
                    summary = stringResource(R.string.scroll_bounce_stretch_summary),
                    value = stretch,
                    onValueChange = { stretch = it },
                    onValueChangeFinished = {
                        writeInt(KEY_SCROLL_STRETCH, stretch.roundToInt())
                    },
                    valueRange = MIN_STRETCH.toFloat()..MAX_STRETCH.toFloat(),
                    steps = (MAX_STRETCH - MIN_STRETCH) / STRETCH_STEP - 1,
                    displayValue = "${stretch.roundToInt()}%",
                    enabled = springScroll,
                    onReset = {
                        stretch = DEFAULT_STRETCH.toFloat()
                        writeInt(KEY_SCROLL_STRETCH, DEFAULT_STRETCH)
                    },
                )
            }
            item {
                SliderPreference(
                    title = stringResource(R.string.scroll_bounce_velocity),
                    summary = stringResource(R.string.scroll_bounce_velocity_summary),
                    value = velocity,
                    onValueChange = { velocity = it },
                    onValueChangeFinished = {
                        writeInt(KEY_SCROLL_VELOCITY, velocity.roundToInt())
                    },
                    valueRange = MIN_VELOCITY.toFloat()..MAX_VELOCITY.toFloat(),
                    steps = (MAX_VELOCITY - MIN_VELOCITY) / VELOCITY_STEP - 1,
                    displayValue = "${velocity.roundToInt()}%",
                    enabled = springScroll,
                    onReset = {
                        velocity = DEFAULT_VELOCITY.toFloat()
                        writeInt(KEY_SCROLL_VELOCITY, DEFAULT_VELOCITY)
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.scroll_bounce_footer),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}
