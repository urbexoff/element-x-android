/*
 * Copyright 2026 urbexoff (PSK element fork).
 *
 * SPDX-License-Identifier: AGPL-3.0-only.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.compound.psk

import androidx.compose.ui.graphics.Color
import io.element.android.compound.tokens.generated.SemanticColors
import io.element.android.compound.tokens.generated.compoundColorsDark
import io.element.android.compound.tokens.generated.compoundColorsLight

/**
 * PSK brand palette, approved on 2026-12-04 (see PROJECT_STATE.md, ADR-009, and docs/psk/palette.md).
 *
 * Variant A: brand red for accents, with soft tinted avatars, counters and the compose button.
 * Dark themes use a lighter red, [RedOnDark], so that it stays readable on dark backgrounds.
 */
object PskPalette {
    // Brand colours, taken from the vector logo.
    val Red = Color(0xFFE12725)
    val Graphite = Color(0xFF524F4E)
    val Gray = Color(0xFF70706F)
    val Ink = Color(0xFF1D1D1B)

    // Light theme.
    val RedHovered = Color(0xFFC81E1C)
    val RedPressed = Color(0xFFB01A18)
    val RedSubtle = Color(0xFFFBE3E2)
    val RedBorderSubtle = Color(0xFFF09A97)
    val ChatBackground = Color(0xFFF2F1EF)
    val OutgoingBubble = Color(0xFFFBE3E2)
    val IncomingBubble = Color(0xFFFFFFFF)
    val AvatarRedBg = Color(0xFFFBDCDA)
    val AvatarRedFg = Color(0xFFB3201E)
    val AvatarGraphiteBg = Color(0xFFECEAE8)
    val AvatarGraphiteFg = Color(0xFF5F5B59)
    val AvatarSandBg = Color(0xFFF5EBD8)
    val AvatarSandFg = Color(0xFF7A5A1E)

    // Dark and AMOLED themes.
    val RedOnDark = Color(0xFFF0524D)
    val RedOnDarkHovered = Color(0xFFF36B67)
    val RedOnDarkPressed = Color(0xFFF58480)
    val RedOnDarkSubtle = Color(0xFF4A2320)
    val RedOnDarkBorderSubtle = Color(0xFF8F3532)
    val TextOnDark = Color(0xFFF2F1F0)
    val TextSecondaryOnDark = Color(0xFFA3A09E)
    val CanvasDark = Color(0xFF1C1B1B)
    val ChatBackgroundDark = Color(0xFF141313)
    val OutgoingBubbleDark = Color(0xFF4A2320)
    val IncomingBubbleDark = Color(0xFF2A2828)
    val AvatarRedBgDark = Color(0xFF3A2120)
    val AvatarRedFgDark = Color(0xFFF0918D)
    val AvatarGraphiteBgDark = Color(0xFF34312F)
    val AvatarGraphiteFgDark = Color(0xFFD6D2D0)
    val AvatarSandBgDark = Color(0xFF3A3020)
    val AvatarSandFgDark = Color(0xFFE0C48E)
}

/**
 * Compound light colours with the PSK palette applied.
 */
val pskColorsLight: SemanticColors = with(PskPalette) {
    compoundColorsLight.copy(
        bgAccentRest = Red,
        bgAccentHovered = RedHovered,
        bgAccentPressed = RedPressed,
        bgAccentSelected = Red.copy(alpha = 0.12f),
        bgAccentSubtle = RedSubtle,
        bgActionPrimaryRest = Red,
        bgActionPrimaryHovered = RedHovered,
        bgActionPrimaryPressed = RedPressed,
        bgBadgeAccent = AvatarRedBg,
        textBadgeAccent = AvatarRedFg,
        borderAccentPrimary = Red,
        borderAccentSubtle = RedBorderSubtle,
        gradientActionStop1 = RedBorderSubtle,
        gradientActionStop2 = Color(0xFFE8524F),
        gradientActionStop3 = Red,
        gradientActionStop4 = RedPressed,
        // No pink haze behind the top bar or a focused message: the header stays plain (ADR-009).
        gradientSubtleStop1 = Color.Transparent,
        gradientSubtleStop2 = Color.Transparent,
        gradientSubtleStop3 = Color.Transparent,
        gradientSubtleStop4 = Color.Transparent,
        gradientSubtleStop5 = Color.Transparent,
        gradientSubtleStop6 = Color.Transparent,
        iconAccentPrimary = Red,
        iconAccentTertiary = Red,
        textActionAccent = Red,
        textPrimary = Ink,
        textActionPrimary = Ink,
        iconPrimary = Ink,
        textSecondary = Gray,
        iconSecondary = Gray,
        bgDecorative1 = AvatarRedBg,
        textDecorative1 = AvatarRedFg,
        bgDecorative2 = AvatarGraphiteBg,
        textDecorative2 = AvatarGraphiteFg,
        bgDecorative3 = AvatarSandBg,
        textDecorative3 = AvatarSandFg,
        bgDecorative4 = AvatarRedBg,
        textDecorative4 = AvatarRedFg,
        bgDecorative5 = AvatarGraphiteBg,
        textDecorative5 = AvatarGraphiteFg,
        bgDecorative6 = AvatarSandBg,
        textDecorative6 = AvatarSandFg,
    )
}

/**
 * Compound dark colours with the PSK palette applied. The AMOLED (black) theme is derived from it by [io.element.android.compound.theme.ElementTheme].
 */
val pskColorsDark: SemanticColors = with(PskPalette) {
    compoundColorsDark.copy(
        bgCanvasDefault = CanvasDark,
        bgAccentRest = RedOnDark,
        bgAccentHovered = RedOnDarkHovered,
        bgAccentPressed = RedOnDarkPressed,
        bgAccentSelected = RedOnDark.copy(alpha = 0.16f),
        bgAccentSubtle = RedOnDarkSubtle,
        bgActionPrimaryRest = RedOnDark,
        bgActionPrimaryHovered = RedOnDarkHovered,
        bgActionPrimaryPressed = RedOnDarkPressed,
        bgBadgeAccent = RedOnDarkSubtle,
        textBadgeAccent = AvatarRedFgDark,
        borderAccentPrimary = RedOnDark,
        borderAccentSubtle = RedOnDarkBorderSubtle,
        gradientActionStop1 = RedOnDarkPressed,
        gradientActionStop2 = RedOnDarkHovered,
        gradientActionStop3 = RedOnDark,
        gradientActionStop4 = Red,
        // No pink haze behind the top bar or a focused message: the header stays plain (ADR-009).
        gradientSubtleStop1 = Color.Transparent,
        gradientSubtleStop2 = Color.Transparent,
        gradientSubtleStop3 = Color.Transparent,
        gradientSubtleStop4 = Color.Transparent,
        gradientSubtleStop5 = Color.Transparent,
        gradientSubtleStop6 = Color.Transparent,
        iconAccentPrimary = RedOnDark,
        iconAccentTertiary = RedOnDark,
        textActionAccent = RedOnDark,
        textPrimary = TextOnDark,
        textActionPrimary = TextOnDark,
        iconPrimary = TextOnDark,
        textSecondary = TextSecondaryOnDark,
        iconSecondary = TextSecondaryOnDark,
        bgDecorative1 = AvatarRedBgDark,
        textDecorative1 = AvatarRedFgDark,
        bgDecorative2 = AvatarGraphiteBgDark,
        textDecorative2 = AvatarGraphiteFgDark,
        bgDecorative3 = AvatarSandBgDark,
        textDecorative3 = AvatarSandFgDark,
        bgDecorative4 = AvatarRedBgDark,
        textDecorative4 = AvatarRedFgDark,
        bgDecorative5 = AvatarGraphiteBgDark,
        textDecorative5 = AvatarGraphiteFgDark,
        bgDecorative6 = AvatarSandBgDark,
        textDecorative6 = AvatarSandFgDark,
    )
}
