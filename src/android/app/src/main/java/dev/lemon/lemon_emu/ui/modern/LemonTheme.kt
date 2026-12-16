// SPDX-FileCopyrightText: Copyright 2026 Lemon-Project
// SPDX-License-Identifier: GPL-3.0-or-later

package dev.lemon.lemon_emu.ui.modern

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dev.lemon.lemon_emu.R

/** KSWITCH palette: deep navy, cyan for actions, violet accents and red for danger. */
object LemonColors {
    val Background = Color(0xFF080B14)
    val Surface = Color(0xFF111827)
    val SurfaceRaised = Color(0xFF202B40)
    val Outline = Color(0xFF334155)
    val Text = Color(0xFFF1F5F9)
    val TextMuted = Color(0xFFCBD5E1)
    val Lemon = Color(0xFF38BDF8)
    val OnLemon = Color(0xFF082F49)
    val Violet = Color(0xFFA78BFA)
    val Red = Color(0xFFFF6B57)
}

/** Title face (Bricolage Grotesque) and body face (DM Sans), both variable fonts bundled in res/font. */
@OptIn(ExperimentalTextApi::class)
object LemonFonts {
    private fun face(resId: Int, weight: Int) = Font(
        resId = resId,
        weight = FontWeight(weight),
        variationSettings = FontVariation.Settings(FontVariation.weight(weight))
    )

    val Title: FontFamily = FontFamily(
        face(R.font.bricolage_grotesque, 600),
        face(R.font.bricolage_grotesque, 700),
        face(R.font.bricolage_grotesque, 800)
    )
    val Body: FontFamily = FontFamily(
        face(R.font.dm_sans, 400),
        face(R.font.dm_sans, 500),
        face(R.font.dm_sans, 600),
        face(R.font.dm_sans, 700)
    )
}

object LemonType {
    val Display = TextStyle(
        fontFamily = LemonFonts.Title,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 26.sp,
        letterSpacing = (-0.3).sp,
        color = LemonColors.Text
    )
    val Heading = TextStyle(
        fontFamily = LemonFonts.Title,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 20.sp,
        color = LemonColors.Text
    )
    val Button = TextStyle(
        fontFamily = LemonFonts.Body,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = LemonColors.Text
    )
    val Body = TextStyle(
        fontFamily = LemonFonts.Body,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        color = LemonColors.TextMuted
    )
    val Label = TextStyle(
        fontFamily = LemonFonts.Body,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        letterSpacing = 1.2.sp,
        color = LemonColors.Lemon
    )
}
