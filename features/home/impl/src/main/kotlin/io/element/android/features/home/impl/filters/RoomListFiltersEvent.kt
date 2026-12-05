/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2024, 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.home.impl.filters

sealed interface RoomListFiltersEvent {
    data class ToggleFilter(val filter: RoomListFilter) : RoomListFiltersEvent
    data object ClearSelectedFilters : RoomListFiltersEvent

    // PSK: Telegram-style tabs select one filter at a time.
    data class SelectOnlyFilter(val filter: RoomListFilter) : RoomListFiltersEvent
}
