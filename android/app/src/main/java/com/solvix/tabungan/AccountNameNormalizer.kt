package com.solvix.tabungan

import java.util.Locale

/**
 * Satu nama kanonik untuk akun yang dipakai di seluruh aplikasi.
 *
 * Data lama tetap boleh menyimpan variasi nama, tetapi semua pembacaan dan
 * penulisan baru melewati fungsi ini supaya "Sinarmas" dan "Bank Sinarmas"
 * (termasuk variasi bank, e-wallet, saham, dan crypto lainnya) tidak menjadi
 * dua aset yang berbeda.
 */
fun normalizeAccountName(raw: String): String {
  val cleaned = raw.trim().replace(Regex("\\s+"), " ")
  if (cleaned.isBlank()) return "Lainnya"

  val lower = cleaned.lowercase(Locale.ROOT)
  if (cleaned == "-" || lower == "lainnya" || lower == "other") return "Lainnya"

  canonicalFromAliases(lower, BANK_ALIASES)?.let { return it }
  canonicalFromAliases(lower, WALLET_ALIASES)?.let { return it }

  val researched = AccountIconManager.researchAccount(cleaned)
  return when (researched.category) {
    AccountCategory.BANK,
    AccountCategory.EWALLET,
    AccountCategory.CASH,
    -> researched.cleanName.trim().replace(Regex("\\s+"), " ")

    AccountCategory.CRYPTO -> {
      canonicalFromAliases(lower, CRYPTO_EXCHANGE_ALIASES)
        ?: if (isGenericCrypto(lower)) "Aset Kripto (Crypto)" else researched.cleanName
    }

    AccountCategory.INVESTMENT -> {
      canonicalFromAliases(lower, INVESTMENT_ALIASES)
        ?: if (isGenericInvestment(lower)) "Investasi / Saham" else researched.cleanName
    }

    AccountCategory.OTHER -> cleaned
  }
}

/** Normalisasi daftar pilihan akun dengan tetap mempertahankan label Other/Lainnya. */
fun normalizeAccountOptions(options: Iterable<String>, otherLabel: String): List<String> {
  return options
    .map { option ->
      if (option.equals(otherLabel, ignoreCase = true)) otherLabel else normalizeAccountName(option)
    }
    .filter { it.isNotBlank() && !it.equals(otherLabel, ignoreCase = true) }
    .distinctBy { it.lowercase(Locale.ROOT) }
    .plus(otherLabel)
}

/** Mengembalikan string kosong untuk field akun yang memang kosong. */
fun normalizeStoredAccountName(raw: String): String {
  return raw.trim().takeIf { it.isNotBlank() }?.let(::normalizeAccountName).orEmpty()
}

/** Menyamakan field akun pada transaksi lama maupun transaksi yang baru dibuat. */
fun normalizeMoneyEntryAccounts(entry: MoneyEntry): MoneyEntry {
  return entry.copy(
    sourceOrMethod = if (entry.type == EntryType.Transfer) {
      normalizeStoredAccountName(entry.sourceOrMethod)
    } else {
      entry.sourceOrMethod
    },
    channelOrBank = normalizeStoredAccountName(entry.channelOrBank),
  )
}

private fun isGenericCrypto(lower: String): Boolean {
  val compact = lower.replace(Regex("[^a-z0-9]"), "")
  return compact in setOf("crypto", "kripto", "koin", "token", "cryptocurrency", "asetkripto") ||
    lower.contains("aset kripto") || lower.contains("crypto asset") || lower.contains("crypto wallet")
}

private fun isGenericInvestment(lower: String): Boolean {
  val compact = lower.replace(Regex("[^a-z0-9]"), "")
  return compact in setOf("saham", "stocks", "stock", "investasi", "investment", "reksadana", "mutualfund") ||
    lower.contains("reksa dana") || lower.contains("aset saham") || lower.contains("stock asset")
}

private fun canonicalFromAliases(lower: String, aliases: Map<String, String>): String? {
  return aliases.entries
    .sortedByDescending { it.key.length }
    .firstOrNull { matchesAlias(lower, it.key) }
    ?.value
}

private fun matchesAlias(lower: String, alias: String): Boolean {
  val normalizedAlias = alias.lowercase(Locale.ROOT)
  if (normalizedAlias.length <= 4 && normalizedAlias.all { it.isLetterOrDigit() }) {
    return lower.split(Regex("[^a-z0-9]+"))
      .any { it == normalizedAlias }
  }
  return lower.contains(normalizedAlias)
}

private val BANK_ALIASES = linkedMapOf(
  "standard chartered" to "Standard Chartered",
  "bank of america" to "Bank of America",
  "wells fargo" to "Wells Fargo",
  "line bank" to "LINE Bank",
  "linebank" to "LINE Bank",
  "bank sinarmas" to "Bank Sinarmas",
  "sinarmas" to "Bank Sinarmas",
  "cimb niaga" to "CIMB Niaga",
  "bank permata" to "Bank Permata",
  "bank mandiri" to "Bank Mandiri",
  "bank bca" to "Bank BCA",
  "bank bri" to "Bank BRI",
  "bank bni" to "Bank BNI",
  "bank bsi" to "Bank BSI",
  "bank jago" to "Bank Jago",
  "bank danamon" to "Bank Danamon",
  "bank muamalat" to "Bank Muamalat",
  "bank panin" to "Bank Panin",
  "bank mega" to "Bank Mega",
  "bank btn" to "Bank BTN",
  "bank bjb" to "Bank BJB",
  "bank jateng" to "Bank Jateng",
  "bank jatim" to "Bank Jatim",
  "bank bengkulu" to "Bank Bengkulu",
  "bank sumut" to "Bank Sumut",
  "bank nagari" to "Bank Nagari",
  "bank kalbar" to "Bank Kalbar",
  "bank kalsel" to "Bank Kalsel",
  "bank papua" to "Bank Papua",
  "bank aceh" to "Bank Aceh",
  "bank riau" to "Bank Riau Kepri",
  "bank jambi" to "Bank Jambi",
  "bank dki" to "Bank DKI",
  "bank bali" to "Bank BPD Bali",
  "bank lampung" to "Bank Lampung",
  "bank maluku" to "Bank Maluku",
  "bank ntb" to "Bank NTB Syariah",
  "bank ntt" to "Bank NTT",
  "bank sulutgo" to "Bank SulutGo",
  "bank kaltimtara" to "Bank Kaltimtara",
  "sulselbar" to "Bank Sulselbar",
  "papua" to "Bank Papua",
  "bengkulu" to "Bank Bengkulu",
  "aceh" to "Bank Aceh",
  "riau" to "Bank Riau Kepri",
  "jambi" to "Bank Jambi",
  "dki" to "Bank DKI",
  "sumut" to "Bank Sumut",
  "nagari" to "Bank Nagari",
  "kalbar" to "Bank Kalbar",
  "kalsel" to "Bank Kalsel",
  "sulutgo" to "Bank SulutGo",
  "kaltimtara" to "Bank Kaltimtara",
  "maluku" to "Bank Maluku",
  "ntb" to "Bank NTB Syariah",
  "ntt" to "Bank NTT",
  "bali" to "Bank BPD Bali",
  "lampung" to "Bank Lampung",
  "bank bca digital" to "blu by BCA Digital",
  "blu" to "blu by BCA Digital",
  "bank neo commerce" to "Bank Neo Commerce (BNC)",
  "bankneocommerce" to "Bank Neo Commerce (BNC)",
  "bnc" to "Bank Neo Commerce (BNC)",
  "btpn" to "Jenius (BTPN)",
  "jenius" to "Jenius (BTPN)",
  "seabank" to "SeaBank",
  "sea bank" to "SeaBank",
  "superbank" to "Superbank",
  "aladin" to "Bank Aladin Syariah",
  "krom" to "Krom Bank",
  "allobank" to "Allo Bank",
  "allo bank" to "Allo Bank",
  "ocbc nisp" to "OCBC",
  "ocbc" to "OCBC",
  "nisp" to "OCBC",
  "maybank" to "Maybank",
  "commonwealth" to "Bank Commonwealth",
  "digibank" to "DBS digibank",
  "dbs" to "DBS digibank",
  "tmrw" to "TMRW by UOB",
  "uob" to "TMRW by UOB",
  "citibank" to "Citibank",
  "citi" to "Citibank",
  "stanchart" to "Standard Chartered",
  "bofa" to "Bank of America",
  "barclays" to "Barclays",
  "chase" to "Chase",
  "wellsfargo" to "Wells Fargo",
  "bca" to "Bank BCA",
  "mandiri" to "Bank Mandiri",
  "bri" to "Bank BRI",
  "bni" to "Bank BNI",
  "bsi" to "Bank BSI",
  "cimb" to "CIMB Niaga",
  "niaga" to "CIMB Niaga",
  "permata" to "Bank Permata",
  "jago" to "Bank Jago",
  "danamon" to "Bank Danamon",
  "mega" to "Bank Mega",
  "btn" to "Bank BTN",
  "panin" to "Bank Panin",
  "muamalat" to "Bank Muamalat",
  "bjb" to "Bank BJB",
  "jateng" to "Bank Jateng",
  "jatim" to "Bank Jatim",
)

private val WALLET_ALIASES = linkedMapOf(
  "shopeepay" to "ShopeePay",
  "shopee pay" to "ShopeePay",
  "link aja" to "LinkAja",
  "linkaja" to "LinkAja",
  "transferwise" to "Wise",
  "cash app" to "Cash App",
  "cashapp" to "Cash App",
  "astrapay" to "AstraPay",
  "payoneer" to "Payoneer",
  "paypal" to "PayPal",
  "revolut" to "Revolut",
  "skrill" to "Skrill",
  "gopay" to "GoPay",
  "go-pay" to "GoPay",
  "gojek" to "GoPay",
  "ovo" to "OVO",
  "dana" to "DANA",
  "doku" to "DOKU",
  "i.saku" to "i.saku",
  "isaku" to "i.saku",
  "sakuku" to "Sakuku",
  "flip" to "Flip",
  "wise" to "Wise",
  "venmo" to "Venmo",
  "spay" to "ShopeePay",
)

private val CRYPTO_EXCHANGE_ALIASES = linkedMapOf(
  "trust wallet" to "Trust Wallet",
  "metamask" to "MetaMask",
  "tokocrypto" to "Tokocrypto",
  "indodax" to "Indodax",
  "coinbase" to "Coinbase",
  "binance" to "Binance",
  "bybit" to "Bybit",
  "pintu" to "Pintu",
  "reku" to "Reku",
  "kucoin" to "KuCoin",
  "bitget" to "Bitget",
  "kraken" to "Kraken",
  "upbit" to "Upbit",
  "luno" to "Luno",
  "phantom" to "Phantom",
  "okx" to "OKX",
)

private val INVESTMENT_ALIASES = linkedMapOf(
  "stockbit" to "Stockbit",
  "bareksa" to "Bareksa",
  "bibit" to "Bibit",
  "ajaib" to "Ajaib",
  "pluang" to "Pluang",
  "indopremier" to "IPOT",
  "ipot" to "IPOT",
  "mirae asset" to "Mirae Asset",
  "mirae" to "Mirae Asset",
)
