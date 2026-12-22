package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/** Verifies complete Brazilian Portuguese (PT-BR) translation coverage and default language for JMTV. */
class PortugueseCompleteTest {
    private val pt = I18nCore.CODES.indexOf("pt")

    @Before
    fun setUp() {
        I18nCore.load(
            DictW, DictA, DictB, DictC, DictD, DictE, DictF, DictG, DictH, DictI,
            DictJ, DictK, DictL, DictM, DictN, DictO, DictP,
            DictEn1, DictEn2, DictEn3, DictEn4, DictPm, DictT051, DictT055, DictSport,
            DictT031, DictAudio, DictPhone, DictT070, DictT071, DictT078, DictT079,
            DictTrailer, DictT080, DictT081, DictT082, DictT083, DictT084, DictRel153,
            DictT106, DictT109, DictT160, DictLastMod, DictT153, DictT180, DictMdbList,
            DictPtCompleteExtras
        )
        loadUiTexts()
        loadT151Texts()
        loadT169Texts()
        loadT181Texts()
        loadT168Texts()
        loadT208Texts()
        loadT210Texts()
        loadT212Texts()
        I18nCore.loadColumn(
            pt,
            DictSportPt, DictPt1, DictPt2, DictPt3, DictPt4, DictPt5, DictPt6, DictPt7,
            DictT070Pt, DictT106Pt, DictT109Pt, DictLastModPt,
            DictT160Pt, DictT153Pt, DictT180Pt, DictMdbListPt, DictRel153Pt,
            DictPtW, DictPtComplete
        )
    }

    @Test
    fun portugueseBrazilIsDefaultLanguage() {
        assertEquals("pt", General.lang)
        assertEquals("Português (Brasil)", I18nCore.NATIVE[pt])
        assertEquals(pt, I18nCore.indexForSystem("pt"))
        assertEquals(pt, PhoneImportLogic.langIndex("pt-BR,pt;q=0.9,en;q=0.8"))
    }

    @Test
    fun everyCompletePtLineHasValidPlaceholdersAndNoEmojis() {
        val ph = Regex("""\{#?\d\}""")
        for (line in DictPtComplete.lines()) {
            val trimmed = line.trim()
            if (trimmed.isEmpty() || trimmed.startsWith("#")) continue
            assertTrue("missing separator in line: $trimmed", '¦' in trimmed)
            val (key, tr) = trimmed.split('¦', limit = 2)
            assertTrue("empty PT-BR translation for: $key", tr.isNotBlank())
            assertEquals(
                "placeholders differ for: $key",
                ph.findAll(key).map { it.value }.sorted().toList(),
                ph.findAll(tr).map { it.value }.sorted().toList()
            )
            for (ch in tr) {
                val c = ch.code
                val pictographic = c in 0x2190..0x21FF && ch != '→' && ch != '↑' && ch != '↓' ||
                    c in 0x2300..0x23FF || c in 0x2460..0x27BF ||
                    c in 0x2B00..0x2BFF || c in 0xFF01..0xFF0F || Character.isSurrogate(ch)
                assertFalse("Emoji/pictograph U+${Integer.toHexString(c)} in: $tr", pictographic)
            }
        }
    }

    @Test
    fun previouslyMissingAndEnglishCopiedAreasTranslateToPtBr() {
        // Trakt (DictT031 / DictT071)
        assertEquals("Conectado ao Trakt", I18nCore.translate("Mit Trakt verbunden", pt))
        assertEquals("A cada 6 horas", I18nCore.translate("Alle 6 Stunden", pt))
        // Audio levelling (DictAudio)
        assertEquals("Nivelar volume", I18nCore.translate("Ton angleichen", pt))
        assertEquals("Modo noturno", I18nCore.translate("Nachtmodus", pt))
        // Boomer mode & Home customizer (DictJ)
        assertEquals("Iniciar Modo Simplificado agora", I18nCore.translate("Boomer Mode jetzt starten", pt))
        assertEquals("Personalizar tela inicial", I18nCore.translate("Startseite anpassen", pt))
        // Google Drive Sync (DictN)
        assertEquals("Backup salvo no Google Drive.", I18nCore.translate("In Google Drive gesichert.", pt))
        assertEquals("Desconectar do Google", I18nCore.translate("Von Google trennen", pt))
        // Watched status & device keyboard (DictK)
        assertEquals("Marcar como assistido", I18nCore.translate("Als gesehen markieren", pt))
        assertEquals("Teclado do aparelho na busca", I18nCore.translate("Tastatur des Geräts in der Suche", pt))
        // UI literals, Demo mode, Timezones (DictPtCompleteExtras)
        assertEquals("Termina às 22:15", I18nCore.translate("Endet um 22:15", pt))
        assertEquals("Canal de Exemplo 3", I18nCore.translate("Beispiel-Sender 3", pt))
        assertEquals("Erro na sincronização em tempo real: timeout", I18nCore.translate("Live sync error: timeout", pt))
        assertEquals("Berlim · Viena · Zurique · Zagreb · Belgrado", I18nCore.translate("Berlin · Wien · Zürich · Zagreb · Belgrad", pt))
        // Previously Spanish / German / PT-PT leaks in Settings & DictPt6
        assertEquals("Conta", I18nCore.translate("Konto", pt))
        assertEquals("Redefinir tudo", I18nCore.translate("Alles zurücksetzen", pt))
        assertEquals("Versão, fontes, atualizações", I18nCore.translate("Version, Quellen, Updates", pt))
        assertEquals("Continuar sem lista", I18nCore.translate("Weiter ohne Playlist", pt))
        assertEquals("TV ao vivo + Filmes e Séries", I18nCore.translate("Live TV + Filme & Serien", pt))
        assertEquals("Endereço MAC", I18nCore.translate("MAC-Adresse", pt))
        assertEquals("Salvar chave do MDBList", I18nCore.translate("MDBList-Schlüssel speichern", pt))
        assertEquals("Ajustar margens da tela (calibração)", I18nCore.translate("Bildschirmrand einstellen (Kalibrierung)", pt))
        assertEquals("https://api.github.com/repos/jonasmikea/JMTV/releases/latest", AppUpdate.DEFAULT_URL)
        assertEquals("https://github.com/jonasmikea/JMTV/releases/latest/download/update.json", AppUpdate.PRIMARY_URL)
        // Brand rebrand to JMTV (zero IPVIO in PT-BR translations)
        assertEquals("Sobre o JMTV", I18nCore.translate("Über IPVIO Stream", pt))
        assertEquals("JMTV Navy", I18nCore.translate("IPVIO Navy", pt))
        assertEquals("Diagnóstico JMTV", I18nCore.translate("IPVIO Diagnose", pt))
        assertTrue(I18nCore.translate("IPVIO Stream ist nur ein Abspielgerät. Die App liefert selbst keine Sender, Filme, Serien und keine Playlist. Den Link oder die Zugangsdaten bekommst du von deinem IPTV-Anbieter oder aus deiner eigenen Quelle. Wir können dir keinen Link nennen.", pt).contains("JMTV"))
        assertFalse(I18nCore.translate("IPVIO Stream ist nur ein Abspielgerät. Die App liefert selbst keine Sender, Filme, Serien und keine Playlist. Den Link oder die Zugangsdaten bekommst du von deinem IPTV-Anbieter oder aus deiner eigenen Quelle. Wir können dir keinen Link nennen.", pt).contains("IPVIO", ignoreCase = true))
        assertFalse(I18nCore.translate("Gleicht Favoriten, Verlauf und Einstellungen zwischen deinen Geräten ab. Die App legt in deinem Google Drive den Ordner „IPVIO Stream Sync“ an und sieht nur diesen Ordner, sonst nichts.", pt).contains("IPVIO", ignoreCase = true))
    }

    @Test
    fun phoneImportPageRendersInPtBr() {
        val page = PhoneImportLogic.page(pt, PhoneImportLogic.Features(upload = true, transfer = true, crash = true, epg = true, list = true, keys = true, vpn = true))
        assertTrue(page.contains("Enviar para a TV"))
        assertTrue(page.contains("ou portal Stalker"))
        assertTrue(page.contains("Configuração WireGuard (VPN)"))
        assertTrue(page.contains("Mostrar último relatório de falha"))
    }
}
