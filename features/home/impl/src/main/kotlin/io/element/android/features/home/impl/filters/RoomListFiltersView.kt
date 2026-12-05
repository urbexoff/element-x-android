/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2024, 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.home.impl.filters

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import io.element.android.compound.theme.ElementTheme
import io.element.android.features.home.impl.R
import io.element.android.libraries.designsystem.modifiers.fadingEdge
import io.element.android.libraries.designsystem.modifiers.horizontalFadingEdgesBrush
import io.element.android.libraries.designsystem.preview.ElementPreview
import io.element.android.libraries.designsystem.preview.PreviewsDayNight
import io.element.android.libraries.designsystem.theme.components.Surface
import io.element.android.libraries.designsystem.theme.components.Text
import io.element.android.libraries.testtags.TestTags
import io.element.android.libraries.testtags.testTag

/**
 * PSK (ADR-011): Telegram-style folder tabs. A capsule with "All" and one tab per filter, each with the number of chats
 * that have unread messages. One tab is selected at a time.
 */
@Composable
fun RoomListFiltersView(
    state: RoomListFiltersState,
    modifier: Modifier = Modifier
) {
    val lazyListState = rememberLazyListState()
    // The capsule hugs its tabs; when they do not fit, the row scrolls and its edges fade so no tab is cut by the border.
    Surface(
        modifier = modifier
            .padding(horizontal = 12.dp)
            .height(34.dp),
        shape = CircleShape,
        color = ElementTheme.colors.bgCanvasDefault,
        border = BorderStroke(1.dp, ElementTheme.colors.borderInteractiveSecondary),
        shadowElevation = 2.dp,
    ) {
        LazyRow(
            modifier = Modifier.fadingEdge(
                horizontalFadingEdgesBrush(
                    showLeft = lazyListState.canScrollBackward,
                    showRight = lazyListState.canScrollForward,
                )
            ),
            state = lazyListState,
            contentPadding = PaddingValues(3.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            item("all") {
                RoomListFilterTab(
                    modifier = Modifier.testTag(TestTags.homeScreenClearFilters),
                    title = stringResource(R.string.psk_filter_all),
                    unreadCount = state.allUnreadCount,
                    selected = !state.hasAnyFilterSelected,
                    onClick = { state.eventSink(RoomListFiltersEvent.ClearSelectedFilters) },
                )
            }
            // Tabs keep a fixed order, unlike Element's chips which reorder and hide incompatible filters.
            val selectedFilters = state.selectedFilters()
            RoomListFilter.entries.forEach { filter ->
                val isSelected = filter in selectedFilters
                item(filter) {
                    RoomListFilterTab(
                        title = stringResource(id = filter.stringResource),
                        unreadCount = state.unreadCounts[filter] ?: 0,
                        selected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                state.eventSink(RoomListFiltersEvent.SelectOnlyFilter(filter))
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun RoomListFilterTab(
    title: String,
    unreadCount: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val background by animateColorAsState(
        targetValue = if (selected) ElementTheme.colors.bgAccentSubtle else Color.Transparent,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "tab background colour",
    )
    val contentColor = if (selected) ElementTheme.colors.textActionAccent else ElementTheme.colors.textSecondary
    Row(
        modifier = modifier
            .fillMaxHeight()
            .clip(CircleShape)
            .background(background)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Text(
            text = title,
            style = ElementTheme.typography.fontBodySmMedium,
            color = contentColor,
            maxLines = 1,
        )
        if (unreadCount > 0) {
            Text(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (selected) ElementTheme.colors.bgActionPrimaryRest else ElementTheme.colors.textSecondary)
                    .widthIn(min = 17.dp)
                    .padding(horizontal = 5.dp),
                text = if (unreadCount > 999) "999+" else unreadCount.toString(),
                style = ElementTheme.typography.fontBodyXsMedium,
                color = if (selected) ElementTheme.colors.textOnSolidPrimary else ElementTheme.colors.bgCanvasDefault,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
        }
    }
}

@PreviewsDayNight
@Composable
internal fun RoomListFiltersViewPreview(@PreviewParameter(RoomListFiltersStatePreviewParam::class) state: RoomListFiltersState) = ElementPreview {
    RoomListFiltersView(
        modifier = Modifier.padding(vertical = 4.dp),
        state = state,
    )
}
