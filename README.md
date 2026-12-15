# JMTV

**Player IPTV gratuito e de código aberto em Português do Brasil (PT-BR) para Android TV, Google TV, Amazon Fire TV e Android.**

> Projeto baseado no [IPVIO Stream](https://github.com/Emrodev/IPVIO-Stream) (licença **GPL-3.0**), adaptado para o ecossistema **Projetos DEV-JM** com foco inicial em localização 100% PT-BR e evolução contínua de recursos.

> **Aviso importante:** O JMTV **não fornece nenhum conteúdo**. Ele não contém canais, listas, filmes ou séries — é apenas um reprodutor para listas que **você** adiciona (Xtream Codes, M3U ou portal Stalker). Utilize somente fontes legais às quais você tenha acesso.

---

## Principais recursos

- **100% em Português (Brasil) por padrão:** menus, configurações, TV ao vivo, filmes, séries, Central de Esportes, Trakt, sincronização via Google Drive, Modo Simplificado, Modo Demo e interface web do controle remoto pelo celular.
- **TV ao vivo com Guia de TV (EPG):** categorias, favoritos, listas próprias de canais, programação atual/próxima, lembretes, pausa/retrocesso ao vivo (*time-shift*) e gravação.
- **Filmes e Séries:** catálogo com *Continuar assistindo*, filtros por gênero/ano/avaliação/país, agrupamento automático de temporadas e reprodução automática do próximo episódio.
- **Player avançado (Media3 / ExoPlayer + FFmpeg):** suporte a HLS, MPEG-DASH e MPEG-TS, áudio AC3/E-AC3/DTS por software, nivelamento de volume, escolha e busca online de legendas (SubDL/OpenSubtitles), tela dupla e *multi view*.
- **Controle remoto pelo celular:** escaneie o QR Code na TV (mesmo Wi-Fi) para adicionar listas, buscar filmes/séries/canais, controlar o player, organizar categorias e enviar chaves de API sem digitar no controle da TV.
- **Perfis, Controle Parental e Sincronização:** perfis separados com PIN, controle parental, backup/restauração e sincronização via Google Drive próprio.

---

## Requisitos e compilação

- **Android:** 7.0 (API 24) ou superior.
- **Stack:** Kotlin, Jetpack Compose (sem Material3), AndroidX Media3/ExoPlayer, FFmpeg audio decoder, WireGuard VPN, OkHttp, Coil e WorkManager.
- **Compilar e rodar testes unitários:**
  ```bash
  ./gradlew testDebugUnitTest
  ./gradlew assembleDebug
  ```

---

## Licença e créditos

Este projeto é distribuído sob a licença **GNU General Public License v3.0 (GPL-3.0)** — consulte [LICENSE](LICENSE) e [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

Baseado no trabalho original de **Emrodev** em [IPVIO-Stream](https://github.com/Emrodev/IPVIO-Stream).
