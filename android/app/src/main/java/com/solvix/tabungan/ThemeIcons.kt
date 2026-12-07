package com.solvix.tabungan

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PieChart
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.rounded.ThumbDown
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.ui.graphics.vector.ImageVector

fun isFormalTheme(theme: ThemeName): Boolean =
  theme == ThemeName.StandardLight || theme == ThemeName.StandardDark

/**
 * Abstraksi icon visual untuk mendukung Vector Drawable (Material 3)
 * pada tema Standard dan Themed Badge pada tema Kartun.
 */
sealed class ThemedVisualIcon {
  data class Vector(val imageVector: ImageVector) : ThemedVisualIcon()
  data class ThemedBadge(val symbol: String) : ThemedVisualIcon()
}

data class ThemeIconSet(
  val app: String,
  val dashboard: String,
  val income: String,
  val expense: String,
  val dreams: String,
  val history: String,
  val insights: String,
  val loans: String,
  val aiChat: String,
  val calculator: String,
  val report: String,
  val profile: String,
  val settings: String,
  val themes: String,
)

private val ThemeIconMap = mapOf(
  ThemeName.StandardLight to ThemeIconSet(
    app = "💰",
    dashboard = "🏠",
    income = "📥",
    expense = "🧾",
    dreams = "🌟",
    history = "📒",
    insights = "🧠",
    loans = "💳",
    aiChat = "🤖",
    calculator = "🧮",
    report = "📈",
    profile = "👤",
    settings = "⚙️",
    themes = "🎨",
  ),
  ThemeName.StandardDark to ThemeIconSet(
    app = "🌕",
    dashboard = "🌐",
    income = "💹",
    expense = "💸",
    dreams = "🔮",
    history = "🗃️",
    insights = "🧠",
    loans = "🏦",
    aiChat = "🛰️",
    calculator = "🧩",
    report = "📉",
    profile = "🧑‍💻",
    settings = "🛠️",
    themes = "🌑",
  ),
  ThemeName.CartoonFood to ThemeIconSet(
    app = "🍩",
    dashboard = "🍽️",
    income = "🍔",
    expense = "🍟",
    dreams = "🎂",
    history = "📜",
    insights = "☕",
    loans = "🍪",
    aiChat = "🍳",
    calculator = "🍭",
    report = "📊",
    profile = "👨‍🍳",
    settings = "🍴",
    themes = "🧁",
  ),
  ThemeName.CartoonSpace to ThemeIconSet(
    app = "🌠",
    dashboard = "🛸",
    income = "🚀",
    expense = "🌌",
    dreams = "🧑‍🚀",
    history = "🛰️",
    insights = "🪐",
    loans = "☄️",
    aiChat = "🤖",
    calculator = "🧭",
    report = "📡",
    profile = "👽",
    settings = "🔭",
    themes = "🌟",
  ),
  ThemeName.CartoonMonster to ThemeIconSet(
    app = "👾",
    dashboard = "🏰",
    income = "💰",
    expense = "👹",
    dreams = "🎃",
    history = "📜",
    insights = "🔮",
    loans = "🧛",
    aiChat = "🧠",
    calculator = "🧮",
    report = "📊",
    profile = "😈",
    settings = "⚙️",
    themes = "🧪",
  ),
  ThemeName.CartoonHero to ThemeIconSet(
    app = "🦸",
    dashboard = "🏟️",
    income = "⚡",
    expense = "💥",
    dreams = "🏆",
    history = "🗃️",
    insights = "💡",
    loans = "⛓️",
    aiChat = "🦾",
    calculator = "⏱️",
    report = "📈",
    profile = "🦹",
    settings = "🛡️",
    themes = "🎯",
  ),
  ThemeName.CartoonSea to ThemeIconSet(
    app = "🐠",
    dashboard = "🌊",
    income = "🪙",
    expense = "⚓",
    dreams = "🐋",
    history = "📜",
    insights = "🐚",
    loans = "🐙",
    aiChat = "🐬",
    calculator = "🦀",
    report = "🌊",
    profile = "🤿",
    settings = "☸️",
    themes = "⭐",
  ),
  ThemeName.CartoonPlant to ThemeIconSet(
    app = "🌻",
    dashboard = "🌿",
    income = "🌱",
    expense = "🍂",
    dreams = "🌸",
    history = "🪵",
    insights = "🌳",
    loans = "🌵",
    aiChat = "🐝",
    calculator = "🌰",
    report = "📈",
    profile = "🧑‍🌾",
    settings = "🪴",
    themes = "💐",
  ),
  ThemeName.CartoonPinky to ThemeIconSet(
    app = "🎀",
    dashboard = "💖",
    income = "💎",
    expense = "🛍️",
    dreams = "👑",
    history = "📖",
    insights = "🔮",
    loans = "💘",
    aiChat = "🧸",
    calculator = "🪞",
    report = "✨",
    profile = "👗",
    settings = "🪄",
    themes = "💄",
  ),
  ThemeName.CartoonColorful to ThemeIconSet(
    app = "🤹",
    dashboard = "🎪",
    income = "🎈",
    expense = "🎆",
    dreams = "🎡",
    history = "🎟️",
    insights = "🎯",
    loans = "🎭",
    aiChat = "🤡",
    calculator = "🎲",
    report = "🎢",
    profile = "🤠",
    settings = "🎡",
    themes = "🎩",
  ),
)

fun themeAppIcon(theme: ThemeName): String {
  return ThemeIconMap[theme]?.app ?: "💰"
}

fun themePageIcon(theme: ThemeName, page: Page): String {
  val set = ThemeIconMap[theme]
  if (set == null) return "📌"
  return when (page) {
    Page.Dashboard -> set.dashboard
    Page.Income -> set.income
    Page.Expense -> set.expense
    Page.Transfer -> "🔁"
    Page.Dreams -> set.dreams
    Page.History -> set.history
    Page.Insights -> set.insights
    Page.Loans -> set.loans
    Page.AIChat -> set.aiChat
    Page.Calculator -> set.calculator
    Page.Report -> set.report
    Page.Profile -> set.profile
    Page.Settings -> set.settings
    Page.Themes -> set.themes
  }
}

/**
 * Mengembalikan [ThemedVisualIcon] modern:
 * - Pada StandardLight & StandardDark: Menggunakan Material 3 Rounded Vector Icon
 * - Pada 8 tema Kartun: Menggunakan Themed Badge sesuai karakter tematik tema tersebut
 */
fun themePageVisualIcon(theme: ThemeName, page: Page): ThemedVisualIcon {
  return when (theme) {
    ThemeName.StandardLight, ThemeName.StandardDark -> {
      val vector = when (page) {
        Page.Dashboard -> Icons.Rounded.Dashboard
        Page.Income -> Icons.Rounded.AccountBalanceWallet
        Page.Expense -> Icons.AutoMirrored.Rounded.ReceiptLong
        Page.Transfer -> Icons.Rounded.SwapHoriz
        Page.Dreams -> Icons.Rounded.Stars
        Page.History -> Icons.Rounded.History
        Page.Insights -> Icons.Rounded.Psychology
        Page.Loans -> Icons.Rounded.CreditCard
        Page.AIChat -> Icons.Rounded.SmartToy
        Page.Calculator -> Icons.Rounded.Calculate
        Page.Report -> Icons.Rounded.Assessment
        Page.Profile -> Icons.Rounded.Person
        Page.Settings -> Icons.Rounded.Settings
        Page.Themes -> Icons.Rounded.Palette
      }
      ThemedVisualIcon.Vector(vector)
    }
    else -> {
      ThemedVisualIcon.ThemedBadge(themePageIcon(theme, page))
    }
  }
}

/**
 * Mengembalikan visual icon untuk section umum (chart, trend, kategori).
 */
fun themeSectionVisualIcon(theme: ThemeName, iconType: String, cartoonEmoji: String): ThemedVisualIcon {
  return when (theme) {
    ThemeName.StandardLight, ThemeName.StandardDark -> {
      val vector = when (iconType) {
        "pie" -> Icons.Rounded.PieChart
        "trend" -> Icons.AutoMirrored.Rounded.TrendingUp
        "bar" -> Icons.Rounded.BarChart
        "wallet" -> Icons.Rounded.AccountBalanceWallet
        "history" -> Icons.Rounded.History
        "target" -> Icons.Rounded.TrackChanges
        "health" -> Icons.Rounded.HealthAndSafety
        "debt" -> Icons.Rounded.Schedule
        "bell" -> Icons.Rounded.Notifications
        "category" -> Icons.Rounded.Category
        "logout" -> Icons.AutoMirrored.Rounded.Logout
        "admin" -> Icons.Rounded.AdminPanelSettings
        "more" -> Icons.Rounded.MoreHoriz
        "warning" -> Icons.Rounded.WarningAmber
        "delete" -> Icons.Rounded.DeleteOutline
        "edit" -> Icons.Rounded.Edit
        "pdf" -> Icons.Rounded.Description
        "csv" -> Icons.Rounded.TableChart
        "import" -> Icons.Rounded.FileUpload
        "export" -> Icons.Rounded.FileDownload
        "calendar" -> Icons.Rounded.CalendarMonth
        "search" -> Icons.Rounded.Search
        "camera" -> Icons.Rounded.CameraAlt
        "attach" -> Icons.Rounded.AttachFile
        "tip" -> Icons.Rounded.Lightbulb
        "flame" -> Icons.Rounded.LocalFireDepartment
        "sparkles" -> Icons.Rounded.AutoAwesome
        "thumb_up" -> Icons.Rounded.ThumbUp
        "thumb_down" -> Icons.Rounded.ThumbDown
        "refresh" -> Icons.Rounded.Refresh
        "clock" -> Icons.Rounded.Schedule
        "copy" -> Icons.Rounded.ContentCopy
        "save" -> Icons.Rounded.Save
        "arrow_up" -> Icons.Rounded.ArrowUpward
        "arrow_down" -> Icons.Rounded.ArrowDownward
        "swap" -> Icons.Rounded.SwapHoriz
        "check" -> Icons.Rounded.CheckCircle
        "light_mode" -> Icons.Rounded.LightMode
        "dark_mode" -> Icons.Rounded.DarkMode
        else -> Icons.Rounded.Info
      }
      ThemedVisualIcon.Vector(vector)
    }
    else -> ThemedVisualIcon.ThemedBadge(cartoonEmoji)
  }
}

