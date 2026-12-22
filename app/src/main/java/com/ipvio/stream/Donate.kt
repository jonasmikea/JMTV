package com.ipvio.stream

import android.content.Context
import androidx.compose.runtime.Composable

/** Optional support info for JMTV (free and open source under GPL-3.0). */
object Donate {
    const val URL = "https://github.com/jonasmikea/JMTV"
    val SHORT: String get() = URL.removePrefix("https://")
}

@Composable
internal fun DonateSection(@Suppress("UNUSED_PARAMETER") ctx: Context) {
    SectionTitle("Sobre o JMTV")
    Hint("O JMTV é gratuito, sem anúncios e de código aberto (GPL-3.0).")
}
