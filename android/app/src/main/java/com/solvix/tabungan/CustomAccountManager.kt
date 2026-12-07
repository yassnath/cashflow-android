package com.solvix.tabungan

import android.content.Context

object CustomAccountManager {
  private const val PREFS_NAME = "custom_accounts_prefs"
  private const val KEY_CUSTOM_ACCOUNTS = "saved_custom_accounts"
  private const val KEY_CUSTOM_SOURCES = "saved_custom_sources"

  fun getCustomAccounts(context: Context): List<String> {
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    val raw = (prefs.getStringSet(KEY_CUSTOM_ACCOUNTS, emptySet()) ?: emptySet()).toList()
    val normalized = raw
      .map(::normalizeAccountName)
      .filter { it.isNotBlank() && !it.equals("Lainnya", ignoreCase = true) }
      .distinctBy { it.lowercase() }
      .sorted()
    if (normalized.toSet() != raw.toSet()) {
      prefs.edit().putStringSet(KEY_CUSTOM_ACCOUNTS, normalized.toSet()).apply()
    }
    return normalized
  }

  fun addCustomAccount(context: Context, name: String): String {
    val normalized = normalizeAccountName(name)
    if (normalized.isBlank() || normalized.equals("Lainnya", ignoreCase = true)) return ""
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    val set = (prefs.getStringSet(KEY_CUSTOM_ACCOUNTS, emptySet()) ?: emptySet()).toMutableSet()
    set.removeAll { normalizeAccountName(it).equals(normalized, ignoreCase = true) }
    set.add(normalized)
    prefs.edit().putStringSet(KEY_CUSTOM_ACCOUNTS, set).apply()
    return normalized
  }

  fun getCustomSources(context: Context): List<String> {
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    return (prefs.getStringSet(KEY_CUSTOM_SOURCES, emptySet()) ?: emptySet())
      .filter { it.isNotBlank() }
      .distinctBy { it.trim().lowercase() }
      .sorted()
  }

  fun addCustomSource(context: Context, name: String) {
    val trimmed = name.trim()
    if (trimmed.isBlank() || trimmed.equals("Lainnya", ignoreCase = true) || trimmed.equals("Other", ignoreCase = true)) return
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    val set = (prefs.getStringSet(KEY_CUSTOM_SOURCES, emptySet()) ?: emptySet()).toMutableSet()
    set.add(trimmed)
    prefs.edit().putStringSet(KEY_CUSTOM_SOURCES, set).apply()
  }
}
