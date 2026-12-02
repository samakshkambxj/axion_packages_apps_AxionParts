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

import android.content.ContentResolver
import android.os.UserHandle
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.android.internal.util.axbar.AxBarSettings

internal const val AXBAR_MASTER_KEY = "status_bar_show_dynamic_island"
internal const val AXBAR_SYSTEM_PREFIX = "status_bar_dynamic_island_"

@Stable
internal class AxBarEditorState(private val resolver: ContentResolver) {
    var settings by mutableStateOf(AxBarSettings.read(resolver, UserHandle.USER_CURRENT))
        private set

    var revision by mutableIntStateOf(0)
        private set

    fun update(key: String, value: Any) = update(key to value)

    fun update(vararg changes: Pair<String, Any>) {
        var updated = settings
        for ((key, value) in changes) {
            updated = updated.with(key, value)
        }
        settings = updated
        updated.write(resolver, UserHandle.USER_CURRENT)
    }

    fun updateCards(cards: List<AxBarSettings.Card>) {
        val updated = settings.withCards(cards)
        settings = updated
        updated.write(resolver, UserHandle.USER_CURRENT)
    }

    fun updateCard(
        id: String,
        transform: (AxBarSettings.Card) -> AxBarSettings.Card,
    ) {
        updateCards(settings.cards.map { card -> if (card.id == id) transform(card) else card })
    }

    fun removeCard(id: String) {
        updateCards(settings.cards.filterNot { card -> card.id == id })
    }

    fun reset() {
        AxBarSettings.reset(resolver, UserHandle.USER_CURRENT)
        settings = AxBarSettings.read(resolver, UserHandle.USER_CURRENT)
        revision++
    }

    companion object {
        fun systemDefault(key: String): Int = AxBarSettings.systemDefaults()[key] ?: 0
    }
}
