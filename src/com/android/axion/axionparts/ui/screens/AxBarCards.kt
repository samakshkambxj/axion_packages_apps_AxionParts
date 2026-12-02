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
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.axion.axionparts.R
import com.android.axion.compose.preferences.ClickablePreference
import com.android.axion.compose.preferences.ListPreference
import com.android.axion.compose.preferences.PreferenceGroup
import com.android.axion.compose.preferences.SwitchPreference
import com.android.internal.util.axbar.AxBarSettings

private val AXBAR_CARD_TYPES =
    listOf(
        "clock" to R.string.axbar_card_clock,
        "timer" to R.string.axbar_card_timer,
        "barcode" to R.string.axbar_card_barcode,
        "brightness" to R.string.axbar_card_brightness,
        "volume" to R.string.axbar_card_volume,
        "flashlight" to R.string.axbar_card_flashlight,
        "battery" to R.string.axbar_card_battery,
    )

@Composable
internal fun AxBarCardsPage(editor: AxBarEditorState) {
    val cards = editor.settings.cards
    val cardTypes = AXBAR_CARD_TYPES.map { (type, title) -> type to stringResource(title) }
    val canAdd = cards.size < AxBarSettings.MAX_CARDS

    AxBarPage {
        PreferenceGroup {
            item {
                ListPreference(
                    title = stringResource(R.string.axbar_add_card),
                    summary =
                        when {
                            !canAdd -> stringResource(R.string.axbar_card_limit)
                            cards.isEmpty() -> stringResource(R.string.axbar_no_cards)
                            else -> stringResource(R.string.axbar_card_count, cards.size)
                        },
                    options = cardTypes,
                    value = "",
                    onValueChange = { type ->
                        val title = cardTypes.firstOrNull { it.first == type }?.second ?: return@ListPreference
                        var card = AxBarSettings.Card.create(type, title)
                        when (type) {
                            "timer" -> card = card.with("minutes", 5)
                            "barcode" ->
                                card = card.with("value", "AxBar").with("format", "QR_CODE")
                        }
                        editor.updateCards(editor.settings.cards + card)
                    },
                    enabled = canAdd,
                )
            }
        }

        if (cards.isNotEmpty()) Spacer(Modifier.height(20.dp))

        cards.forEach { card ->
            key(card.id) {
                AxBarCardEditor(editor = editor, card = card)
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun AxBarCardEditor(editor: AxBarEditorState, card: AxBarSettings.Card) {
    val typeTitle =
        AXBAR_CARD_TYPES.firstOrNull { it.first == card.type }?.let { stringResource(it.second) }
            ?: card.type
    val displayTitle = card.title.ifBlank { typeTitle }

    PreferenceGroup(title = displayTitle, collapsible = true, initiallyExpanded = false) {
        item {
            AxBarTextPreference(
                title = stringResource(R.string.axbar_card_title),
                label = stringResource(R.string.axbar_card_title_hint),
                value = card.title,
                emptySummary = typeTitle,
                onConfirm = { title ->
                    val updatedTitle = title.trim().ifBlank { typeTitle }
                    editor.updateCard(card.id) { it.with("title", updatedTitle) }
                },
            )
        }
        item {
            SwitchPreference(
                title = stringResource(R.string.axbar_card_enabled),
                checked = card.isEnabled,
                onCheckedChange = { enabled ->
                    editor.updateCard(card.id) { it.with("enabled", enabled) }
                },
            )
        }
        item {
            SwitchPreference(
                title = stringResource(R.string.axbar_card_lockscreen),
                checked = card.isAllowedOnLockscreen,
                onCheckedChange = { allowed ->
                    editor.updateCard(card.id) { it.with("lockscreen", allowed) }
                },
            )
        }
        item {
            AxBarValueSlider(
                title = stringResource(R.string.axbar_card_height),
                summary = "",
                value = card.height,
                min = 64,
                max = 480,
                interval = 4,
                unit = "dp",
                onCommit = { height ->
                    editor.updateCard(card.id) { it.with("height", height) }
                },
            )
        }
        if (card.type == "timer") {
            item {
                AxBarValueSlider(
                    title = stringResource(R.string.axbar_timer_minutes),
                    summary = "",
                    value = card.integer("minutes", 5, 1, 180),
                    min = 1,
                    max = 180,
                    unit = "min",
                    onCommit = { minutes ->
                        editor.updateCard(card.id) { it.with("minutes", minutes) }
                    },
                )
            }
        }
        if (card.type == "barcode") {
            item {
                AxBarTextPreference(
                    title = stringResource(R.string.axbar_barcode_value),
                    label = stringResource(R.string.axbar_barcode_value_hint),
                    value = card.text("value", ""),
                    emptySummary = stringResource(R.string.axbar_barcode_empty),
                    onConfirm = { value ->
                        editor.updateCard(card.id) { it.with("value", value) }
                    },
                )
            }
        }
        item {
            ClickablePreference(
                title = stringResource(R.string.axbar_remove_card),
                summary = stringResource(R.string.axbar_remove_card_summary, displayTitle),
                onClick = { editor.removeCard(card.id) },
            )
        }
    }
}
