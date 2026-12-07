package com.solvix.tabungan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.solvix.tabungan.LocalStrings
import com.solvix.tabungan.LocalThemeName
import com.solvix.tabungan.Page
import com.solvix.tabungan.SectionTitle
import com.solvix.tabungan.ThemeCard
import com.solvix.tabungan.ThemeName
import com.solvix.tabungan.themeAppIcon
import com.solvix.tabungan.themePageIcon

@Composable
fun ThemesPage(currentTheme: ThemeName, onThemeSelected: (ThemeName) -> Unit) {
  val strings = LocalStrings.current
  Column {
    SectionTitle(icon = themePageVisualIcon(LocalThemeName.current, Page.Themes), title = strings["section_themes_title"], subtitle = strings["section_themes_subtitle"])
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      ThemeCard(
        emoji = themeAppIcon(ThemeName.StandardLight),
        label = strings["theme_standard_light"],
        active = currentTheme == ThemeName.StandardLight,
        background = Color(0xFFEEF4FF),
        vectorIcon = Icons.Rounded.LightMode,
      ) {
        onThemeSelected(ThemeName.StandardLight)
      }
      ThemeCard(
        emoji = themeAppIcon(ThemeName.StandardDark),
        label = strings["theme_standard_dark"],
        active = currentTheme == ThemeName.StandardDark,
        background = Color(0xFF141C30),
        vectorIcon = Icons.Rounded.DarkMode,
      ) {
        onThemeSelected(ThemeName.StandardDark)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonFood), strings["theme_food"], currentTheme == ThemeName.CartoonFood, Color(0xFFFFEEDB)) {
        onThemeSelected(ThemeName.CartoonFood)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonSpace), strings["theme_space"], currentTheme == ThemeName.CartoonSpace, Color(0xFF171B42)) {
        onThemeSelected(ThemeName.CartoonSpace)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonMonster), strings["theme_monster"], currentTheme == ThemeName.CartoonMonster, Color(0xFFD8FBE5)) {
        onThemeSelected(ThemeName.CartoonMonster)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonHero), strings["theme_hero"], currentTheme == ThemeName.CartoonHero, Color(0xFFE2ECFF)) {
        onThemeSelected(ThemeName.CartoonHero)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonSea), strings["theme_sea"], currentTheme == ThemeName.CartoonSea, Color(0xFFD7F4FE)) {
        onThemeSelected(ThemeName.CartoonSea)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonPlant), strings["theme_plant"], currentTheme == ThemeName.CartoonPlant, Color(0xFFE0FBDC)) {
        onThemeSelected(ThemeName.CartoonPlant)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonPinky), strings["theme_pinky"], currentTheme == ThemeName.CartoonPinky, Color(0xFFFFE0EE)) {
        onThemeSelected(ThemeName.CartoonPinky)
      }
      ThemeCard(themeAppIcon(ThemeName.CartoonColorful), strings["theme_colorful"], currentTheme == ThemeName.CartoonColorful, Color(0xFFEEE7FE)) {
        onThemeSelected(ThemeName.CartoonColorful)
      }
    }
  }
}
