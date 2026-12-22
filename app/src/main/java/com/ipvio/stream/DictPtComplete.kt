package com.ipvio.stream

/**
 * Extra source keys (German¦English) used by the phone remote, UI screens, demo mode and time zones
 * that were not yet registered in another dictionary block.
 */
val DictPtCompleteExtras = """
Sortieren¦Sort
Beste Treffer¦Best match
Neueste zuerst¦Newest first
Älteste zuerst¦Oldest first
Beste Bewertung¦Top rated
Bewertung¦Rating
Kategorie¦Category
Falscher Code. Gib die 4 Ziffern vom Fernseher ein.¦Wrong code. Enter the 4 digits shown on the TV.
Zu viele Fehlversuche. Warte eine Minute.¦Too many attempts. Wait one minute.
Zugangsdaten ändern¦Change login
Passwort (leer = unverändert)¦Password (empty = keep)
oder Stalker-Portal¦or Stalker portal
Box-Modell (optional)¦STB model (optional)
Sendungen nachträglich ansehen¦Watch programmes afterwards
Sender mit Archiv¦channels with archive
Live sync error: {0}¦Live sync error: {0}
Last automatic backup failed: {0}¦Last automatic backup failed: {0}
Last recording upload failed: {0}¦Last recording upload failed: {0}
Melde dich mit demselben Code auf dem Handy bei deinem Trakt-Konto an:¦Sign in to your Trakt account on your phone with the same code:
Gilt nur, wenn die Steuerleiste zu ist. Eigene Einstellungen, unabhängig von der Uhr.¦Only applies when the control bar is closed. Separate settings, independent of the clock.
Schnell {0}¦Fast {0}
Endet um {0}¦Ends at {0}
Beispiel-Sender {#0}¦Sample Channel {#0}
Beispiel-Live¦Sample Live
Beispiel-Film {#0}¦Sample Movie {#0}
Beispiel-Filme¦Sample Movies
Beispiel-Serie {#0}¦Sample Series {#0}
Beispiel-Serien¦Sample Series
Berlin¦Berlin
Wien¦Vienna
Zürich¦Zurich
Belgrad¦Belgrade
London¦London
Lissabon¦Lisbon
Athen¦Athens
Bukarest¦Bucharest
Moskau¦Moscow
Indien¦India
Tokio¦Tokyo
New York¦New York
Mexiko-Stadt¦Mexico City
Konto¦Account
"""

/**
 * Complete Brazilian Portuguese (PT-BR) translation column.
 * Covers every key missing from DictPt1..DictPt7, replaces English placeholders in DictJ/DictK/DictN/DictO,
 * and translates all phone remote, UI, demo mode and timezone entries.
 */
val DictPtComplete = """
# ---- DictPtCompleteExtras (Phone remote, UI literals, Demo mode, Time zones) ----
Sortieren¦Ordenar
Beste Treffer¦Melhores resultados
Neueste zuerst¦Mais recentes primeiro
Älteste zuerst¦Mais antigos primeiro
Beste Bewertung¦Melhor avaliação
Bewertung¦Avaliação
Kategorie¦Categoria
Falscher Code. Gib die 4 Ziffern vom Fernseher ein.¦Código incorreto. Digite os 4 dígitos mostrados na TV.
Zu viele Fehlversuche. Warte eine Minute.¦Muitas tentativas incorretas. Aguarde um minuto.
Zugangsdaten ändern¦Alterar dados de acesso
Passwort (leer = unverändert)¦Senha (vazio = manter atual)
oder Stalker-Portal¦ou portal Stalker
Box-Modell (optional)¦Modelo da box (opcional)
Sendungen nachträglich ansehen¦Assistir programas já exibidos
Sender mit Archiv¦canais com arquivo
Live sync error: {0}¦Erro na sincronização em tempo real: {0}
Last automatic backup failed: {0}¦Falha no último backup automático: {0}
Last recording upload failed: {0}¦Falha no último envio de gravação: {0}
Melde dich mit demselben Code auf dem Handy bei deinem Trakt-Konto an:¦Faça login na sua conta Trakt pelo celular usando o mesmo código:
Gilt nur, wenn die Steuerleiste zu ist. Eigene Einstellungen, unabhängig von der Uhr.¦Vale apenas quando a barra de controles está fechada. Configuração própria, independente do relógio.
Schnell {0}¦Rápido {0}
Endet um {0}¦Termina às {0}
Beispiel-Sender {#0}¦Canal de Exemplo {#0}
Beispiel-Live¦Ao Vivo (Exemplo)
Beispiel-Film {#0}¦Filme de Exemplo {#0}
Beispiel-Filme¦Filmes (Exemplo)
Beispiel-Serie {#0}¦Série de Exemplo {#0}
Beispiel-Serien¦Séries (Exemplo)
Berlin¦Berlim
Wien¦Viena
Zürich¦Zurique
Belgrad¦Belgrado
London¦Londres
Lissabon¦Lisboa
Athen¦Atenas
Bukarest¦Bucareste
Moskau¦Moscou
Indien¦Índia
Tokio¦Tóquio
New York¦Nova York
Mexiko-Stadt¦Cidade do México

# ---- Missing keys from DictJ / DictEn1 / DictEn4 / DictUi ----
Import & Trakt¦Importar e Trakt
Letterboxd, MyAnimeList, Trakt¦Letterboxd, MyAnimeList, Trakt
Die gespeicherten Zugangsdaten konnten nicht gelesen werden. Bitte füge die Playlist erneut hinzu.¦Não foi possível ler os dados de acesso salvos. Adicione a lista novamente.
Player-Tasten (Live TV)¦Botões do player (TV ao vivo)
Reihenfolge der Tasten¦Ordem dos botões
Wähle, welche Tasten der Live-TV-Player zeigt und in welcher Reihenfolge. Die Spultasten (bei Sendern mit Archiv oder Zeitversatz) und „Einstellungen“ sind immer da. Bildformat, Zusatzbild und Extern öffnen findest du auch im Player-Menü „Einstellungen“.¦Escolha quais botões o player de TV ao vivo mostra e em que ordem. Os botões de avançar e retroceder (em canais com arquivo ou pausa ao vivo) e “Configurações” sempre aparecem. Proporção, tela secundária e abrir externamente também ficam no menu “Configurações” do player.
Links: Senderliste  ·  Rechts: TV-Guide  ·  Hoch und Runter wechseln den Sender¦Esquerda: lista de canais  ·  Direita: guia de TV  ·  Cima e Baixo trocam de canal
Genre-Kategorien in Live TV¦Categorias de gênero na TV ao vivo
Sport, Filme, Dokumentationen, Kinder, Nachrichten und Musik stehen vor den Kategorien deines Anbieters. Aus = nur die Kategorien deines Anbieters, in seiner Reihenfolge, direkt nach „Alle Sender“.¦Esportes, Filmes, Documentários, Infantil, Notícias e Música aparecem antes das categorias do provedor. Desligado = apenas as categorias do seu provedor, na ordem original, logo após “Todos os canais”.
Staffeln zusammenfassen¦Agrupar temporadas
Manche Anbieter führen jede Staffel als eigene Serie („Show S01“, „Show S02“). Ein: diese Staffeln erscheinen als eine Serie. Gilt für Xtream-Playlists. Verlauf und „Meine Liste“ dieser Serien beginnen neu; die alten Einträge bleiben erhalten, wenn du es wieder ausschaltest.¦Alguns provedores listam cada temporada como uma série separada (“Série S01”, “Série S02”). Ligado: essas temporadas aparecem juntas em uma única série. Vale para listas Xtream. O histórico e “Minha lista” dessas séries recomeçam; os registros antigos são preservados se você desligar novamente.
Tunneling-Wiedergabe (Live TV)¦Reprodução em túnel (TV ao vivo)
Lässt Bild und Ton über einen gemeinsamen Hardware-Pfad des Geräts laufen. Kann bei Sendern helfen, bei denen das Bild ruckelt, während der Ton normal läuft. Wirkt nur, wenn das Gerät es für den Sender kann. Bleibt das Bild schwarz oder läuft der Ton versetzt, schalte es aus. Die Ton-Verzögerung kann dabei wirkungslos sein, und mit einem Zusatzbild ist es aus.¦Passa imagem e áudio por um caminho de hardware compartilhado do aparelho. Pode ajudar em canais onde a imagem engasga enquanto o áudio segue normal. Só tem efeito se o dispositivo suportar. Se a tela ficar preta ou o áudio sair de sincronia, desative. O atraso de áudio pode não funcionar com isso ativo, e ele fica desativado ao usar tela dupla.
Mit Trakt verbinden¦Conectar ao Trakt
OMDb (IMDb, Rotten Tomatoes)¦OMDb (IMDb, Rotten Tomatoes)

# ---- Missing keys from DictT031 (Trakt & release highlights) ----
Mit Trakt verbunden¦Conectado ao Trakt
Gesehene Titel bekommen ihr Häkchen, Verlauf und Merkliste erscheinen als Kategorien „Trakt“ bei Filme und Serien. Die App ändert nichts in deinem Trakt-Konto.¦Títulos assistidos ganham marcação, e seu histórico e lista de interesse aparecem como categorias “Trakt” em Filmes e Séries. O aplicativo não altera nada na sua conta Trakt.
Wird synchronisiert …¦Sincronizando …
Zuletzt synchronisiert: {0}¦Última sincronização: {0}
Jetzt synchronisieren¦Sincronizar agora
Trakt trennen¦Desconectar Trakt
Nicht mit Trakt verbunden.¦Não conectado ao Trakt.
Erst eine Playlist laden, dann synchronisieren.¦Carregue uma lista primeiro e depois sincronize.
Trakt hat die Anmeldung abgelehnt. Bitte neu verbinden.¦O Trakt recusou o login. Conecte novamente.
Trakt ist gerade nicht erreichbar. Später erneut versuchen.¦O Trakt está indisponível no momento. Tente novamente mais tarde.
{#0} gesehen · {#1} auf der Merkliste¦{#0} assistidos · {#1} na lista de interesse
Neu: Trakt verbinden. Einstellungen > Import & Trakt > „Mit Trakt verbinden“, die Anmeldung läuft bequem über das Handy¦Novo: conectar ao Trakt. Configurações > Importar e Trakt > “Conectar ao Trakt”, com login prático pelo celular
Trakt-Abgleich: gesehene Filme und Folgen bekommen ihr Häkchen, Verlauf und Merkliste erscheinen als Kategorien bei Filme und Serien¦Sincronização com Trakt: filmes e episódios assistidos recebem marcação, e histórico e lista de interesse aparecem como categorias em Filmes e Séries
Die App liest nur von Trakt und ändert nichts an deinem Trakt-Konto¦O aplicativo apenas lê dados do Trakt e não altera nada na sua conta
Fehlende Serien: gleichnamige Serien bei Xtream und Stalker erscheinen jetzt alle, jede in ihrer Kategorie¦Séries ausentes: séries com o mesmo nome no Xtream e Stalker agora aparecem todas, cada uma em sua categoria
Xtream: Filme und Serien werden vollständig geladen, auch wenn der M3U-Link nur einen Teil liefert. Einmal „Neu laden“ drücken¦Xtream: filmes e séries são carregados por completo, mesmo quando o link M3U entrega só uma parte. Pressione “Recarregar” uma vez
Ton angleichen: leise Live-Sender klingen so laut wie Streaming-Apps (Einstellungen > Ton & Untertitel)¦Nivelar volume: canais ao vivo baixos ficam no mesmo volume de apps de streaming (Configurações > Áudio e legendas)
Staffeln zusammenfassen: Serien, die dein Anbieter Staffel für Staffel führt, werden eine Serie (Einstellungen > Playlists)¦Agrupar temporadas: séries listadas temporada por temporada pelo provedor viram uma só série (Configurações > Listas)
Live-TV-Player: weniger Knöpfe, Zurückspulen bei Sendern mit Archiv und eine eigene Knopf-Auswahl¦Player de TV ao vivo: menos botões, retroceder em canais com arquivo e escolha personalizada de botões
TV-Guide: mehr Sender bekommen ihr Programm, auch ohne passende Sender-ID¦Guia de TV: mais canais recebem programação, mesmo sem ID de canal correspondente
Playlist wechseln ohne Ladebildschirm, große Playlists werden schneller gelesen¦Troca de lista sem tela de carregamento e leitura mais rápida de listas grandes
Fernbedienung: P+ und P- schalten im Player den Sender um¦Controle remoto: P+ e P- trocam de canal no player
MKV-Filme ohne Index lassen sich wieder spulen und fortsetzen¦Filmes MKV sem índice voltam a permitir avançar, retroceder e continuar de onde parou
Gespeicherte Playlists verschwinden auf manchen Boxen nach einem Neustart nicht mehr¦Listas salvas não desaparecem mais após reiniciar em algumas TV boxes
Hochladen über die Handy-Seite funktioniert wieder¦O envio de arquivos pela página do celular voltou a funcionar
Inhaltsmodus „Live TV + Filme & Serien“ wirkt sofort, auch während die Playlist lädt¦O modo de conteúdo “TV ao vivo + Filmes e Séries” é aplicado na hora, mesmo enquanto a lista carrega

# ---- Missing keys from DictAudio ----
Ton angleichen¦Nivelar volume
Klare Sprache¦Vozes mais claras
Nachtmodus¦Modo noturno
Eigene Einstellung¦Personalizado
Maximale Anhebung¦Ganho máximo
Dynamik angleichen¦Equilibrar volume alto e baixo
Dialoge hervorheben¦Realçar diálogos
Stark¦Forte
Viele Sender sind leiser gemischt als YouTube oder Netflix (Fernsehnorm −23 LUFS statt etwa −16). „Standard“ hebt leise Sender automatisch an, gleicht laute und leise Stellen an und macht Dialoge etwas deutlicher – ohne Übersteuern.¦Muitos canais têm áudio mais baixo que YouTube ou Netflix (padrão de TV −23 LUFS em vez de cerca de −16). “Padrão” aumenta canais baixos automaticamente, equilibra trechos altos e baixos e deixa os diálogos mais claros, sem distorcer.
„Klare Sprache“ hebt Stimmen stärker hervor. „Nachtmodus“ dämpft laute Stellen stark – gut zum leisen Hören. Wird der Ton unverändert an einen Receiver durchgeleitet (Dolby, DTS), bleibt er unbearbeitet.¦“Vozes mais claras” destaca ainda mais as falas. “Modo noturno” reduz bastante os sons muito altos, ideal para assistir em volume baixo. Se o áudio for repassado direto para um receiver (Dolby, DTS), ele não é alterado.

# ---- Missing keys from DictPhone ----
Einfach¦Simples
Einträge geladen¦Itens carregados
Auf diesem Gerät gibt es keine Dateiauswahl. Öffne diese Adresse auf dem Handy und spiele dort die Sicherung ein.¦Este aparelho não tem seletor de arquivos. Abra este endereço no celular e restaure o backup por lá.
Auf diesem Gerät gibt es keine Dateiauswahl. Öffne diese Adresse auf dem Handy und lade dort die Playlist-Datei hoch.¦Este aparelho não tem seletor de arquivos. Abra este endereço no celular e envie o arquivo da lista por lá.
Manuell eingeben¦Digitar manualmente
Erweitert¦Avançado
Wartet auf das Handy …¦Aguardando o celular …
oder Playlist-Datei vom Handy¦ou arquivo de lista do celular
TV-Guide-Adresse (EPG, XMLTV)¦Endereço do guia de TV (EPG, XMLTV)
Liste hochladen¦Enviar lista
API-Schlüssel eingeben (TMDB, OMDb, Untertitel)¦Inserir chaves de API (TMDB, OMDb, legendas)
Einstellungen auf ein anderes Gerät übertragen¦Transferir configurações para outro aparelho
Letzten Absturzbericht anzeigen¦Mostrar último relatório de falha
Füge die Schlüssel hier ein, z. B. aus der Zwischenablage. Leere Felder lassen den gespeicherten Schlüssel unverändert.¦Cole as chaves aqui, por exemplo da área de transferência. Campos vazios mantêm a chave já salva.
Die Schlüssel gehören nur dir. Gib sie nicht weiter.¦As chaves são somente suas. Não compartilhe com ninguém.
1. Auf dem alten Gerät die Sicherung herunterladen. 2. Auf dem neuen Gerät diese Seite öffnen und die Datei einspielen.¦1. No aparelho antigo, baixe o backup. 2. No aparelho novo, abra esta página e envie o arquivo.
Sicherung herunterladen¦Baixar backup
Playlists mit Zugangsdaten mitnehmen¦Incluir listas com dados de acesso
Sicherung einspielen¦Restaurar backup
Einspielen¦Restaurar
Die Datei mit Playlists enthält deine Zugangsdaten. Gib sie nicht weiter.¦O arquivo com listas contém seus dados de acesso. Não o compartilhe.
Kein Absturz gespeichert.¦Nenhuma falha registrada.
Text markieren und kopieren, z. B. für einen Fehlerbericht auf GitHub.¦Selecione e copie o texto, por exemplo para relatar um erro no GitHub.
Absturzbericht¦Relatório de falha
Die Datei konnte nicht verwendet werden.¦Não foi possível usar o arquivo.
Eingespielt. Die App startet auf dem Fernseher neu.¦Restaurado. O aplicativo será reiniciado na TV.
Kategorien ein-/ausblenden¦Mostrar/ocultar categorias
Tippen blendet eine Kategorie am Fernseher ein oder aus.¦Toque para mostrar ou ocultar uma categoria na TV.
ausgeblendet¦oculta
Meine Senderlisten¦Minhas listas de canais
Liste importieren (Letterboxd, MyAnimeList, Trakt)¦Importar lista (Letterboxd, MyAnimeList, Trakt)
Liste wurde an den Fernseher gesendet¦Lista enviada para a TV
Diese Playlist wirklich löschen?¦Deseja mesmo excluir esta lista?
Neuer Name:¦Novo nome:
Gesendet. Der Fernseher lädt die Playlist.¦Enviado. A TV está carregando a lista.
Live-TV-Kategorien¦Categorias de TV ao vivo
Genres¦Gêneros
Die Pfeile verschieben eine Kategorie, „Ausblenden“ blendet sie aus, der Stern macht sie zum Favoriten (nur Live TV). Gilt sofort am Fernseher.¦As setas movem a categoria, “Ocultar” a esconde e a estrela marca como favorita (apenas TV ao vivo). As alterações valem na hora na TV.
Anfang¦Início
Ende¦Fim
Inhalte für Erwachsene sind ausgeblendet.¦Conteúdo adulto está oculto.
Inhalte für Erwachsene werden angezeigt.¦Conteúdo adulto está visível.
Anzeigen (PIN nötig)¦Mostrar (exige PIN)
PIN vom Fernseher:¦PIN da TV:
Falsche PIN.¦PIN incorreto.
Gespeichert.¦Salvo.
Lieblingsteams¦Times favoritos
Merken¦Acompanhar
Gemerkt¦Acompanhando
Keine Spiele gefunden.¦Nenhum jogo encontrado.
Noch keine Lieblingsteams. Wähle sie unter „Lieblingsteams“.¦Nenhum time favorito ainda. Escolha seus times em “Times favoritos”.
Noch keine Spiele gemerkt. Tippe bei einem Spiel auf „Merken“; es erscheint dann auch am Fernseher im Mini-Ergebnis.¦Nenhum jogo acompanhado ainda. Toque em “Acompanhar” em um jogo para exibi-lo também no miniplacar da TV.
Live-Ergebnisse sind am Fernseher ausgeschaltet (Sports Hub).¦Os placares ao vivo estão desativados na TV (Central de Esportes).
Kein passender Sender gefunden.¦Nenhum canal correspondente encontrado.
Titel¦Títulos
Starten¦Iniciar
Standardsortierung¦Ordenação padrão
Gilt für alle Listen (Filme, Serien, Kategorien, Suche). „Jahr: neueste zuerst“ zeigt neue Titel oben; Titel ohne Jahr stehen am Ende. „Wie bisher“ lässt jede Liste ihre eigene Sortierung behalten.¦Vale para todas as listas (filmes, séries, categorias, busca). “Ano: mais recentes primeiro” mostra lançamentos no topo; títulos sem ano ficam no final. “Como antes” mantém a ordenação própria de cada lista.
Zwischenspeicher beschädigt¦Cache corrompido
WireGuard-Konfiguration (VPN)¦Configuração WireGuard (VPN)
Import & Trakt (Letterboxd, MyAnimeList, Trakt)¦Importar e Trakt (Letterboxd, MyAnimeList, Trakt)
Exportdatei wählen: Letterboxd ZIP oder CSV, MyAnimeList XML. Titel, die in deiner Playlist vorkommen, kommen in Merkliste bzw. Verlauf.¦Escolha o arquivo exportado: ZIP ou CSV do Letterboxd, ou XML do MyAnimeList. Os títulos encontrados na sua lista entram na lista de interesse ou no histórico.

# ---- Missing keys from DictT071 / DictT078 / DictT079 / DictTrailer / DictT080 / DictT081 ----
Automatisch synchronisieren¦Sincronizar automaticamente
Die App liest deine Trakt-Daten beim Start, sobald die gewählte Zeit abgelaufen ist. Wenn die App nicht geöffnet wird, gibt es keine Abfrage.¦O aplicativo lê seus dados do Trakt ao abrir, assim que o intervalo escolhido passar. Se o app não for aberto, nenhuma consulta é feita.
Alle 6 Stunden¦A cada 6 horas
Alle 12 Stunden¦A cada 12 horas
Nur manuell¦Apenas manualmente
PIN für das neue Profil¦PIN para o novo perfil
PIN wiederholen¦Repita o PIN
4 Ziffern. Mit Zurück bleibt das Profil ohne PIN.¦4 dígitos. Pressionar Voltar deixa o perfil sem PIN.
Aktuelle PIN für „{0}“¦PIN atual para “{0}”
Neue PIN für „{0}“¦Novo PIN para “{0}”
4 Ziffern. Ein Profil mit PIN öffnest du nur mit dieser PIN.¦4 dígitos. Um perfil com PIN só pode ser aberto com esse código.
PIN hinzufügen¦Adicionar PIN
Ein Profil mit PIN lässt sich nur mit dieser PIN öffnen. Die PIN setzt du bei dem Profil mit „PIN hinzufügen“. Das Schloss zeigt, welche Profile eine PIN haben.¦Um perfil com PIN só abre com esse código. Defina o código no perfil em “Adicionar PIN”. O cadeado indica quais perfis têm PIN.
Trailer automatisch abspielen¦Reproduzir trailers automaticamente
Auf der Detailseite startet der Trailer nach 2 Sekunden hinter dem Titel, solange die Knöpfe oben ausgewählt sind. Braucht einen TMDB-Schlüssel.¦Na página de detalhes, o trailer inicia após 2 segundos atrás do título enquanto os botões superiores estiverem selecionados. Requer uma chave do TMDB.
Trailer auf der Startseite¦Trailer na tela inicial
Auf der Startseite startet der Trailer des ausgewählten Titels nach 2 Sekunden hinter dem großen Bild. Braucht einen TMDB-Schlüssel.¦Na tela inicial, o trailer do título selecionado inicia após 2 segundos atrás da imagem em destaque. Requer uma chave do TMDB.
In der App abspielen¦Reproduzir no app
Mit YouTube öffnen¦Abrir no YouTube
Trailer stoppen¦Parar trailer
Trailer weiter¦Continuar trailer
Am Handy öffnen¦Abrir no celular
Am Handy beenden¦Encerrar acesso pelo celular
Auf dem Handy: „Letzten Absturzbericht anzeigen“ öffnen. Dort steht der ganze Bericht als Text und lässt sich markieren und kopieren.¦No celular, abra “Mostrar último relatório de falha”. O relatório completo aparece em texto para selecionar e copiar.
Der Bericht enthält keine Adressen, Benutzernamen oder Passwörter. „Bericht kopieren“ legt ihn nur in die Zwischenablage des Fernsehers. Zum Schicken am Handy nutze „Am Handy öffnen“.¦O relatório não contém endereços, nomes de usuário nem senhas. “Copiar relatório” salva apenas na área de transferência da TV. Para enviar pelo celular, use “Abrir no celular”.

# ---- Replace English copies in DictJ (Boomer Mode, Home Customizer, View Hints) ----
Karten¦Cartões
Boomer Mode jetzt starten¦Iniciar Modo Simplificado agora
Die App wechselt sofort zur einfachen Oberfläche. Stelle vorher alles ein. Zurück zur normalen App: Zurück-Taste 10 Sekunden halten, dann PIN.¦O app muda na hora para a interface simplificada. Configure tudo antes. Para voltar ao app normal: segure o botão Voltar por 10 segundos e digite o PIN.
Automatischer Start nach dem Einschalten: bereit¦Início automático ao ligar: pronto
Automatischer Start: Berechtigung „Über anderen Apps einblenden“ fehlt¦Início automático: falta a permissão “Sobrepor a outros apps”
Im Boomer Mode öffnet sich IPVIO Stream von selbst, sobald der Fernseher oder die Box eingeschaltet wird. Manche Geräte (z. B. einzelne Fire-TV-Modelle) blockieren das trotzdem.¦No Modo Simplificado, o aplicativo abre sozinho assim que a TV ou TV box é ligada. Alguns aparelhos (como certos modelos de Fire TV) podem bloquear isso mesmo assim.
Was der Bildschirm zeigt¦O que a tela mostra
Schalte Reihen ein oder aus und schiebe sie mit „Hoch“ und „Runter“. Reihen ohne Inhalt bleiben automatisch versteckt.¦Ative ou desative fileiras e mova-as com “Subir” e “Descer”. Fileiras vazias ficam ocultas automaticamente.
Wähle aus deiner ganzen Senderliste mit Logos die Sender, die in der Reihe „Meine Sender“ erscheinen. Ohne Auswahl zeigt der Modus deine Live-Favoriten.¦Escolha em toda a sua lista de canais com logos quais aparecem na fileira “Meus canais”. Sem seleção, o modo mostra seus favoritos da TV ao vivo.
Sender auswählen …¦Escolher canais …
Auswahl löschen¦Limpar seleção
Filme und Serien auswählen¦Escolher filmes e séries
Wähle Filme und Serien aus, die in der Reihe „Meine Filme und Serien“ erscheinen. Ein Film startet sofort, bei einer Serie öffnet sich die Folgenliste.¦Escolha filmes e séries para a fileira “Meus filmes e séries”. Filmes iniciam na hora; séries abrem a lista de episódios.
Filme und Serien auswählen …¦Escolher filmes e séries …
Ausgewählt¦Selecionado
Größe der Kacheln¦Tamanho dos blocos
Größe der Schrift¦Tamanho do texto
Markierung: Farbe des Rahmens¦Destaque: cor da borda
Markierung: Dicke des Rahmens¦Destaque: espessura da borda
Zusätzliche helle Innenlinie¦Linha interna clara extra
Macht die Markierung noch deutlicher, auch bei Farbschwäche.¦Deixa o destaque ainda mais nítido, inclusive para daltonismo.
Die markierte Kachel wird leicht größer. Ausschalten = alles bleibt ruhig.¦O bloco selecionado aumenta levemente. Desligado = tudo permanece fixo.
Logos und Bilder zeigen¦Mostrar logos e imagens
Aus = nur der Name in großer Schrift.¦Desligado = apenas o nome em letras grandes.
So kommst du wieder heraus¦Como sair deste modo
Zurück-Taste 10 Sekunden gedrückt halten, dann die PIN eingeben. Am Handy: die Überschrift „Was möchtest du sehen?“ lange berühren.¦Segure o botão Voltar por 10 segundos e digite o PIN. No celular: toque e segure o título “O que você quer assistir?”.
Gerade automatisch: deine Live-Favoriten. Sobald du eine Kachel unten mit OK wählst oder Sender auswählst, stellst du die Reihe selbst zusammen.¦Atualmente automático: seus favoritos da TV ao vivo. Ao selecionar um bloco abaixo com OK ou escolher canais, você monta a fileira do seu jeito.
Du hast die Sender selbst zusammengestellt. OK auf einer Kachel: nach links oder rechts schieben, oder entfernen.¦Você montou esta lista de canais manualmente. Pressione OK em um bloco para mover à esquerda, à direita ou remover.
Aus Favoriten übernehmen¦Copiar dos favoritos
Zuletzt gesehene dazu¦Adicionar assistidos recentemente
Aus Senderliste …¦Da lista de canais …
Noch keine Sender. Wähle oben Sender aus oder markiere sie in Live TV mit dem Stern.¦Nenhum canal ainda. Escolha canais acima ou marque-os com a estrela na TV ao vivo.
Nach links schieben¦Mover para a esquerda
Nach rechts schieben¦Mover para a direita
OK wählt aus oder nimmt wieder heraus¦OK seleciona ou remove
Ausgewählte¦Itens selecionados
Noch nichts ausgewählt.¦Nada selecionado ainda.
Hier gibt es nichts.¦Não há nada aqui.
Große Slideshow¦Destaque grande
Großes Bild oben mit aktuellen Filmen und Serien¦Banner grande no topo com filmes e séries em destaque
Live TV, Filme, Serien, Favoriten und Meine Liste¦TV ao vivo, Filmes, Séries, Favoritos e Minha lista
Uhr und Datum¦Relógio e data
Große Uhr mit dem heutigen Datum¦Relógio grande com a data de hoje
Dort weitermachen, wo du aufgehört hast¦Continue exatamente de onde parou
Meine Sender¦Meus canais
Deine Live-Favoriten als Reihe¦Seus canais favoritos em uma fileira
Live TV gerade¦TV ao vivo agora
Was jetzt auf deinen Sendern läuft¦O que está passando agora nos seus canais
Die beliebtesten Titel des Tages¦Os títulos mais populares de hoje
Weil du etwas geschaut hast¦Porque você assistiu
Ähnliche Titel zu deinem letzten Film oder deiner letzten Serie¦Títulos parecidos com seu último filme ou série
Titel, die du dir gemerkt hast¦Títulos que você salvou
Alles, was du zuletzt gestartet hast¦Tudo o que você iniciou recentemente
Neue Filme¦Novos filmes
Zuletzt hinzugefügte Filme¦Filmes adicionados recentemente
Beste Filme¦Melhores filmes
Die am besten bewerteten Filme¦Os filmes mais bem avaliados
Neue Serien¦Novas séries
Zuletzt hinzugefügte Serien¦Séries adicionadas recentemente
Beste Serien¦Melhores séries
Die am besten bewerteten Serien¦As séries mais bem avaliadas
Serien nach Genre¦Séries por gênero
Reihen für die häufigsten Serien-Genres¦Fileiras dos gêneros de séries mais comuns
Filme nach Genre¦Filmes por gênero
Reihen für die häufigsten Film-Genres¦Fileiras dos gêneros de filmes mais comuns
Große Uhr¦Relógio grande
Uhrzeit und Datum, gut lesbar¦Hora e data bem legíveis
Die Sender, die du ausgewählt hast (sonst die Live-Favoriten)¦Os canais que você escolheu (ou seus favoritos da TV ao vivo)
Filme und Serien dort fortsetzen, wo es aufgehört hat¦Continuar filmes e séries de onde parou
Meine Filme und Serien¦Meus filmes e séries
Die Filme und Serien, die du ausgewählt hast¦Os filmes e séries que você escolheu
Titel aus der Merkliste¦Títulos da lista de interesse
Was zuletzt gestartet wurde¦O que foi iniciado recentemente
Gezeigt¦Visível
Versteckt¦Oculto
Hoch¦Subir
Runter¦Descer
Auf Standard zurücksetzen¦Restaurar padrão
Baue dir deine Startseite: Schalte Reihen und Widgets ein oder aus und schiebe sie mit „Hoch“ und „Runter“ an die Stelle, die du möchtest. Die Änderung gilt sofort, schau danach auf der Startseite nach.¦Monte sua tela inicial: ative ou desative fileiras e widgets e mova-os com “Subir” e “Descer” para a posição desejada. A mudança vale na hora — confira na tela inicial.
Startseite anpassen¦Personalizar tela inicial
Reihen und Widgets wählen und ordnen¦Escolher e organizar fileiras e widgets
Ganz einfach: große Kacheln zum Auswählen¦Super simples: blocos grandes para escolher
SportsHub¦Central de Esportes
Sports Hub¦Central de Esportes
Match Center¦Central de Jogos
Karten: So sehen einzelne Filme und Serien in den Listen aus (Poster oder breites Bild, Größe, Infos).¦Cartões: define a aparência dos filmes e séries nas listas (pôster ou imagem larga, tamanho e informações).
Seitenleiste: Das Menü am Rand mit Startseite, Filme, Serien und Live TV. Du kannst sie links, rechts oder oben anzeigen.¦Barra lateral: o menu lateral com Início, Filmes, Séries e TV ao vivo. Pode ficar à esquerda, à direita ou no topo.
Raster & Ansicht: Wie viele Titel nebeneinander erscheinen und ob Details zum markierten Titel gezeigt werden.¦Grade e visualização: quantos títulos aparecem lado a lado e se os detalhes do título selecionado são exibidos.
Startseite: Aussehen der ersten Seite nach dem Start. Welche Reihen erscheinen, stellst du über „Startseite anpassen“ ein.¦Tela inicial: aparência da primeira tela ao abrir. Escolha quais fileiras aparecem em “Personalizar tela inicial”.
Kategorien: Die Ordner deines Anbieters oder automatische Genres und ihre Darstellung.¦Categorias: as pastas do provedor ou gêneros automáticos e como são exibidos.

# ---- Replace English copies in DictK (Watched status & device keyboard) ----
Staffel gesehen¦Temporada assistida
Staffel zurücksetzen¦Redefinir temporada
Serie gesehen¦Série assistida
Serie zurücksetzen¦Redefinir série
Als gesehen markieren¦Marcar como assistido
Als ungesehen markieren¦Marcar como não assistido
Aus „Zuletzt geschaut“ entfernen¦Remover de “Assistidos recentemente”
OK lange drücken = als gesehen markieren¦Segurar OK = marcar como assistido
OK lange drücken = als ungesehen markieren¦Segurar OK = marcar como não assistido
Tastatur des Geräts in der Suche¦Teclado do aparelho na busca
Aus: die eingebaute Tastatur der App. An: die Tastatur deines Geräts (z. B. Gboard) mit allen Sprachen, Sprachfunktion und Einfügen. Mit OK auf das Suchfeld wird sie geöffnet.¦Desligado: teclado interno do aplicativo. Ligado: teclado do aparelho (ex.: Gboard) com todos os idiomas, busca por voz e colar. Pressione OK no campo de busca para abri-lo.

# ---- Replace English copies in DictN (Google Drive Sync & Backup) ----
Gleicht Favoriten, Verlauf und Einstellungen zwischen deinen Geräten ab. Die App legt in deinem Google Drive den Ordner „IPVIO Stream Sync“ an und sieht nur diesen Ordner, sonst nichts.¦Sincroniza favoritos, histórico e configurações entre seus aparelhos. O app cria a pasta “JMTV Sync” no seu Google Drive e acessa apenas essa pasta, nada mais.
Playlists und API-Schlüssel mitsichern¦Incluir listas e chaves de API no backup
Verschlüsselt mit deinem Sync-Passwort. Ohne das Passwort kann niemand sie lesen, auch Google nicht.¦Criptografado com sua senha de sincronização. Sem essa senha ninguém pode ler os dados, nem mesmo o Google.
Sync-Passwort (mindestens 8 Zeichen)¦Senha de sincronização (mínimo 8 caracteres)
Auf allen Geräten das gleiche Passwort verwenden. Auf dem Fire TV kannst du auch mit der Fire-TV-App am Handy tippen. Vergisst du es, lassen sich die Playlists aus Drive nicht mehr lesen.¦Use a mesma senha em todos os aparelhos. No Fire TV você também pode digitar usando o app do Fire TV no celular. Se esquecer a senha, não será mais possível ler as listas do Drive.
Letzte Sicherung von diesem Gerät: {0}¦Último backup deste aparelho: {0}
Das Sync-Passwort braucht mindestens 8 Zeichen.¦A senha de sincronização precisa ter pelo menos 8 caracteres.
In Google Drive gesichert.¦Backup salvo no Google Drive.
Sicherungen in Drive anzeigen¦Mostrar backups no Drive
In Google Drive gibt es noch keine Sicherung.¦Ainda não há nenhum backup no Google Drive.
Von Google trennen¦Desconectar do Google
Getrennt. Die Sicherungen in Google Drive bleiben erhalten.¦Desconectado. Os backups no Google Drive foram mantidos.
Mit Google verbunden.¦Conectado ao Google.
Die Anmeldung wurde am Handy abgelehnt.¦O login foi recusado no celular.
Der Code ist abgelaufen. Bitte neu verbinden.¦O código expirou. Conecte novamente.
Die Anmeldung bei Google ist fehlgeschlagen.¦Falha ao fazer login no Google.
Warte auf die Bestätigung am Handy …¦Aguardando confirmação no celular …
Sicherung zum Wiederherstellen wählen:¦Escolha um backup para restaurar:
Unbekanntes Gerät¦Aparelho desconhecido
Inhalt der Sicherung¦Conteúdo do backup
App-Version {0}¦Versão do app {0}
Profile: {#0}¦Perfis: {#0}
Favoriten: {#0}¦Favoritos: {#0}
Enthält Playlists und API-Schlüssel (verschlüsselt).¦Contém listas e chaves de API (criptografadas).
Enthält Playlists.¦Contém listas.
Ohne Playlists.¦Sem listas.
Favoriten und Listen¦Favoritos e listas
Verlauf und Weiterschauen¦Histórico e continuar assistindo
Einstellungen, Profile und Ausblendungen¦Configurações, perfis e itens ocultos
Playlists ergänzen¦Adicionar listas
Vorhandene Playlists bleiben. Fehlende API-Schlüssel werden eingetragen.¦As listas atuais são mantidas. Chaves de API ausentes serão preenchidas.
Die gewählten Bereiche werden auf diesem Gerät ersetzt. Vorher legt die App automatisch eine Sicherung an, die du mit „Letzte Wiederherstellung rückgängig“ zurückholen kannst. Die Jugendschutz-PIN bleibt auf diesem Gerät. Danach startet die App neu.¦Os dados escolhidos serão substituídos neste aparelho. Antes disso, o app cria um backup automático que pode ser revertido em “Desfazer última restauração”. O PIN de controle parental permanece neste aparelho. Em seguida, o app reinicia.
Wiederherstellen¦Restaurar
Wiederherstellen …¦Restaurando …
Bitte mindestens einen Bereich wählen.¦Escolha pelo menos uma opção.
Für die Playlists bitte oben das Sync-Passwort eingeben.¦Para restaurar as listas, digite a senha de sincronização acima.
Falsches Sync-Passwort. Es wurde nichts geändert.¦Senha de sincronização incorreta. Nada foi alterado.
Die Sicherheitskopie ließ sich nicht anlegen. Es wurde nichts geändert.¦Não foi possível criar a cópia de segurança. Nada foi alterado.
Diese Sicherung ist ungültig.¦Este backup é inválido.
Vor der letzten Wiederherstellung ({0}) hat die App automatisch eine Sicherung angelegt.¦Antes da última restauração ({0}), o app criou um backup automático.
Letzte Wiederherstellung rückgängig¦Desfazer última restauração
Rückgängig machen ist fehlgeschlagen.¦Falha ao desfazer a restauração.
Nicht mit Google verbunden. Bitte neu verbinden.¦Não conectado ao Google. Conecte novamente.
Keine Verbindung zu Google. Bitte Internet prüfen.¦Sem conexão com o Google. Verifique sua internet.
Google Drive meldet einen Fehler ({#0}).¦O Google Drive informou um erro ({#0}).
Google Drive meldet einen Fehler.¦O Google Drive informou um erro.
Diese Sicherung gibt es in Google Drive nicht mehr.¦Este backup não existe mais no Google Drive.
Diese Sicherung ist zu groß.¦Este backup é grande demais.
Unbekannter Fehler.¦Erro desconhecido.
Unbekannter Fehler: {0}¦Erro desconhecido: {0}
Die Anmeldung bei Google ist fehlgeschlagen: {0}¦Falha ao fazer login no Google: {0}
Keine Verbindung zu Google ({0}). Bitte Internet prüfen.¦Sem conexão com o Google ({0}). Verifique sua internet.
Google Drive meldet einen Fehler ({#0}): {1}¦O Google Drive informou um erro ({#0}): {1}
Google Drive meldet einen Fehler: {0}¦O Google Drive informou um erro: {0}

# ---- Replace English copies in DictO / DictSport ----
Ton¦Áudio
Fortsetzen #{0}: Eintrag {1} bei {#2}s → spielt {3}¦Retomar #{0}: item {1} em {#2}s → reproduzindo {3}
Fortsetzen #{0}: Eintrag {1} bei {#2}s → Folge nicht gefunden, gespeicherte Adresse¦Retomar #{0}: item {1} em {#2}s → episódio não encontrado, usando endereço salvo
Fortsetzen #{0}: Eintrag {1} (nächste) bei {#2}s → spielt {3}¦Retomar #{0}: item {1} (próximo) em {#2}s → reproduzindo {3}
Fortsetzen #{0}: Eintrag {1} (nächste) bei {#2}s → Folge nicht gefunden, gespeicherte Adresse¦Retomar #{0}: item {1} (próximo) em {#2}s → episódio não encontrado, usando endereço salvo
Rallye¦Rali

# ---- Fix German / Spanish leaks from SettingsHub & DictPt6 ----
Konto¦Conta
Weiter ohne Playlist¦Continuar sem lista
MAC-Adresse¦Endereço MAC
Seriennummer (optional)¦Número de série (opcional)
Device ID (optional)¦ID do dispositivo (opcional)
Device ID 2 (optional)¦ID do dispositivo 2 (opcional)
Seriennummer und Device IDs nur eintragen, wenn dein Anbieter sie verlangt (wie bei TiviMate oder STB Emu). Leer = die App erzeugt eigene Werte.¦Informe o número de série e os IDs do dispositivo apenas se o seu provedor exigir (como no TiviMate ou STB Emu). Vazio = o aplicativo gera valores próprios.
Update verfügbar¦Atualização disponível
Neue Version {0} (installiert: {1})¦Nova versão {0} (instalada: {1})
Deine Playlists und Einstellungen bleiben erhalten. Android fragt vor der Installation einmal nach.¦Suas listas e configurações são mantidas. O Android pede confirmação uma vez antes de instalar.
Jetzt aktualisieren¦Atualizar agora
Später¦Mais tarde
Auf Updates prüfen¦Verificar atualizações
Suche nach Updates …¦Verificando atualizações …
Du hast die neueste Version ({0}).¦Você já está na versão mais recente ({0}).
Update anzeigen¦Ver atualização
Keine Verbindung. Prüfe das Netzwerk und versuche es erneut.¦Sem conexão. Verifique sua rede e tente novamente.
Dieser Hinweis erscheint nur einmal.¦Este aviso aparece apenas uma vez.
Nach oben verschieben¦Mover para cima
Nach unten verschieben¦Mover para baixo
An den Anfang verschieben¦Mover para o início
Kategorien sortieren …¦Ordenar categorias …
Anbieter-Reihenfolge¦Ordem do provedor
Eigene Reihenfolge¦Ordem personalizada
Prüfsumme stimmt nicht. Die Datei ist beschädigt oder verändert. Versuche es erneut.¦A soma de verificação não confere. O arquivo está corrompido ou alterado. Tente novamente.
Download unvollständig. Versuche es erneut.¦Download incompleto. Tente novamente.
Die Datei ist keine gültige App-Datei.¦O arquivo não é um aplicativo válido.
Die Datei gehört zu einer anderen App.¦O arquivo pertence a outro aplicativo.
Die Datei ist nicht neuer als die installierte Version.¦O arquivo não é mais recente que a versão instalada.
Die Versionsnummer passt nicht zur Update-Datei.¦O número da versão não corresponde ao arquivo de atualização.
Die Signatur passt nicht zur installierten App. Android würde das Update ablehnen. Erstelle ein Backup, installiere die App neu und stelle das Backup wieder her.¦A assinatura não corresponde ao aplicativo instalado. O Android recusaria a atualização. Faça um backup, reinstale o app e restaure o backup.
Die Signatur konnte nicht geprüft werden.¦Não foi possível verificar a assinatura.
Update-Datei: ungültige Prüfsumme¦Arquivo de atualização: soma de verificação inválida
Update-Datei: Download-Adresse nicht sicher¦Arquivo de atualização: endereço de download não seguro
Dieses Update ist erforderlich.¦Esta atualização é obrigatória.
Diese Seite zurücksetzen¦Redefinir esta página
Diese Seite wurde zurückgesetzt.¦Esta página foi redefinida.
Version, Quellen, Updates¦Versão, fontes, atualizações
Alles zurücksetzen¦Redefinir tudo
Alle Einstellungen auf Standard¦Voltar todas as configurações ao padrão
Alle Einstellungen zurücksetzen?¦Redefinir todas as configurações?
Kategorien suchen, z. B. EU | DE¦Buscar categorias, ex.: BR | Filmes
Keine Kategorie gefunden.¦Nenhuma categoria encontrada.
Alle Treffer aus¦Desativar todos os resultados
Alle Treffer ein¦Ativar todos os resultados
Gefundene Kategorien¦Categorias encontradas
Es werden nicht alle Treffer angezeigt. Grenze die Suche genauer ein – „Alle Treffer“ gilt trotzdem für alle.¦Nem todos os resultados são exibidos. Refine sua busca — “Todos os resultados” continua valendo para todos.
Alle Einstellungen gehen auf die Standardwerte zurück. Playlists, Favoriten, Verlauf und Fortsetzen-Positionen bleiben erhalten. Das lässt sich nicht rückgängig machen.¦Todas as configurações voltam aos valores padrão. Listas, favoritos, histórico e pontos de retomada são preservados. Esta ação não pode ser desfeita.
Alle Einstellungen wurden zurückgesetzt.¦Todas as configurações foram redefinidas.
Senderzeilen¦Linhas de canais
Nachteule¦Coruja noturna
Eisbär¦Urso polar
Tiefsee¦Mar profundo
Mitternachtssnack¦Lanche da madrugada
Sonnenbrand¦Sol escaldante
Eisfach¦Congelador
Waldboden¦Chão da floresta
Live TV + Filme & Serien¦TV ao vivo + Filmes e Séries
Nur Live TV¦Apenas TV ao vivo
Nur Filme & Serien¦Apenas Filmes e Séries
Es gibt keine {0}. Falls es welche geben sollte, prüfe Einstellungen > Playlists: Der Inhaltsmodus dieser Playlist steht vielleicht auf „{1}“.¦Não há {0}. Se deveria haver, confira em Configurações > Listas: o modo de conteúdo desta lista pode estar definido como “{1}”.
Filme oder Serien¦filmes ou séries
Kategorien ein- und ausblenden¦Mostrar e ocultar categorias
Blende einzelne Kategorien aus oder schalte alle aus und nur die gewünschten wieder ein. Ausgeblendete Kategorien verschwinden sofort überall, ohne die Playlist neu zu laden.¦Oculte categorias individuais ou desative todas e ative apenas as desejadas. Categorias ocultas somem na hora em todo o app, sem recarregar a lista.
Live-TV¦TV ao vivo
Zugangsdaten werden nur auf diesem Gerät gespeichert und hier nicht angezeigt. Es ist immer eine Playlist aktiv. Mit „Zur Hauptliste machen“ wechselst du die Liste.¦Os dados de acesso ficam salvos apenas neste aparelho e não são exibidos aqui. Há sempre uma lista ativa. Use “Tornar lista principal” para trocar de lista.
Tippe rechts mit der Tastatur. Gesucht wird im Sendernamen und in der Kategorie.¦Digite usando o teclado à direita. A busca inclui nomes de canais e categorias.
Video-Rate (laut Datei)¦Taxa de bits do vídeo (segundo o arquivo)
Bilder: {#0} gezeigt · {#1} verworfen¦Quadros: {#0} exibidos · {#1} descartados
übergangen: {0}¦ignorado: {0}
gemerkt: {0}¦salvo: {0}
fertig: {0}¦concluído: {0}
fertig: {0}  → als Nächstes {1}¦concluído: {0}  → a seguir {1}
Das Zertifikat des Anbieters passt nicht zur Server-Adresse. Beim Anbieter nach einer aktuellen Adresse fragen.¦O certificado do provedor não corresponde ao endereço do servidor. Peça um endereço atualizado ao provedor.
Der Server des Anbieters lehnt die Verbindung ab (512). Meist ist die Server-Adresse nicht mehr aktuell oder gesperrt.¦O servidor do provedor recusou a conexão (512). Geralmente o endereço do servidor está desatualizado ou bloqueado.
Der Server des Anbieters lehnt die Verbindung ab (512). Meist ist die Server-Adresse nicht mehr aktuell oder gesperrt. Beim Anbieter nach der aktuellen Adresse fragen.¦O servidor do provedor recusou a conexão (512). Geralmente o endereço está desatualizado ou bloqueado. Peça o endereço atual ao provedor.
Datei konnte nicht umbenannt werden¦Não foi possível renomear o arquivo
Download unvollständig¦Download incompleto
{0} (evtl. nicht abspielbar)¦{0} (pode não reproduzir)
Setzt nur die Einstellungen dieser Seite auf die Standardwerte zurück. Alle anderen Seiten bleiben unverändert. Um alles auf einmal zurückzusetzen, nutze Einstellungen > Alles zurücksetzen.¦Redefine apenas as configurações desta página para o padrão. As demais páginas não mudam. Para redefinir tudo de uma vez, use Configurações > Redefinir tudo.
Kleinere Zeilen zeigen mehr Sender auf einmal, das hilft auf großen Fernsehern. Größere Zeilen lassen sich aus der Ferne leichter lesen.¦Linhas menores mostram mais canais ao mesmo tempo, ótimo para TVs grandes. Linhas maiores facilitam a leitura de longe.
Setzt alle Einstellungen auf die Standardwerte zurück: Ansicht, Design, Menü, Player, Ton, Genres, Live TV und mehr. Playlists, Favoriten, Verlauf, Fortsetzen-Positionen und die PIN der Kindersicherung bleiben erhalten. Den Cache leerst du unter Speicher.¦Redefine todas as configurações para o padrão: visualização, aparência, menu, player, áudio, gêneros, TV ao vivo e mais. Listas, favoritos, histórico, retomada e PIN do controle parental são mantidos. Para limpar o cache, acesse Armazenamento.
Nur eine Seite zurücksetzen? Jede Einstellungsseite hat unten ihren eigenen Zurücksetzen-Knopf.¦Quer redefinir apenas uma página? Cada página de configurações tem seu próprio botão de redefinir no final.
Beim Markieren einer Auswahl zeigt die Vorschau sofort die Wirkung, OK übernimmt sie.¦Ao destacar uma opção, a prévia mostra o resultado na hora; pressione OK para aplicar.

# ---- Convert European Portuguese (PT-PT) entries to natural PT-BR ----
Kostenlos unter mdblist.com: anmelden, dann unter Einstellungen > API einen Schlüssel erzeugen. Die Detailseite zeigt damit zusätzlich Wertungen von Metacritic, Letterboxd und Trakt. Der Schlüssel wird verschlüsselt nur auf diesem Gerät gespeichert und nicht gesichert.¦Grátis em mdblist.com: faça login e crie uma chave em Preferences > API. A página de detalhes passa a mostrar também notas do Metacritic, Letterboxd e Trakt. A chave fica salva criptografada apenas neste aparelho e não entra em backups.
Ein MDBList-Schlüssel ist gespeichert.¦Uma chave do MDBList está salva.
MDBList-Schlüssel speichern¦Salvar chave do MDBList
Dieses Gerät kann den Schlüssel nicht sicher speichern. Er wurde nicht gespeichert.¦Este aparelho não consegue salvar a chave com segurança. A chave não foi salva.
Adresse einer öffentlichen Liste von mdblist.com (z. B. mdblist.com/lists/name/liste) oder ihre Nummer. Jede Liste erscheint unter Filme und Serien als Kategorie „MDBList · Name“ mit den Titeln, die in deiner Playlist sind. Bis zu 10 Listen, Aktualisierung einmal am Tag.¦Endereço de uma lista pública do mdblist.com (ex.: mdblist.com/lists/nome/lista) ou o número dela. Cada lista aparece em Filmes e Séries como categoria “MDBList · Nome” com os títulos presentes na sua lista. Até 10 listas, atualizadas uma vez por dia.
Große Vorschau: oben das große Bild des markierten Titels oder Senders, auch bei Live TV mit stummer Sender-Vorschau und Standbildern auf den Live-Karten. Klassisch: die Startseite wie bisher, mit größeren Titeln und ohne Live-Vorschau.¦Prévia grande: no topo, imagem grande do título ou canal selecionado, incluindo na TV ao vivo uma prévia sem som e miniaturas nos cartões ao vivo. Clássico: tela inicial tradicional, com títulos maiores e sem prévia ao vivo.
OK auf einem Sender im TV-Guide zeigt ihn erst in einem kleinen Fenster ohne Ton, der Guide bleibt offen. Ein zweites OK öffnet den Sender im Vollbild. Braucht eine zweite Verbindung deines Anbieters und ist auf schwachen Geräten aus. Standard: aus.¦Pressionar OK em um canal no guia de TV exibe primeiro uma janela pequena sem som, mantendo o guia aberto. Um segundo OK abre em tela cheia. Exige uma segunda conexão do provedor e fica desligado em aparelhos mais fracos. Padrão: desligado.
Zugangsdaten-Adresse (JSON, optional)¦Endereço do arquivo de acesso (JSON, opcional)
Die App liest Server, Benutzername und Passwort aus dieser Datei, beim Start und bei jeder Aktualisierung. Sie wird nur über https:// gelesen; im Heimnetz geht auch http://, wenn du es unten erlaubst.¦O aplicativo lê servidor, usuário e senha deste arquivo ao iniciar e a cada atualização. Só é lido via https://; na rede local também funciona http:// se você permitir abaixo.
Unverschlüsselt im Heimnetz erlauben¦Permitir conexão sem criptografia na rede local
Die Zugangsdaten-Datei konnte nicht gelesen werden. Die Playlist bleibt unverändert.¦Não foi possível ler o arquivo de acesso. A lista permanece inalterada.
Er läuft beim Start immer, auch wenn du zuletzt etwas anderes gesehen hast.¦Abre sempre ao iniciar o app, mesmo que você tenha assistido outra coisa por último.
Einen festen Startsender wählst du mit der Menütaste (oder OK halten) auf einem Sender: „Als Startsender festlegen“.¦Para escolher um canal inicial fixo, pressione a tecla Menu (ou segure OK) em um canal e escolha “Definir como canal inicial”.
Sichert einmal am Tag im Hintergrund in Google Drive, nur im WLAN oder LAN, nicht im Mobilfunk. Mit Sync-Passwort werden auch Playlists mitgesichert. Das Sync-Passwort wird dafür auf diesem Gerät gespeichert.¦Faz backup no Google Drive uma vez por dia em segundo plano, somente no Wi-Fi ou cabo (nunca nos dados móveis). Com senha de sincronização, as listas também entram no backup. A senha de sincronização fica salva neste aparelho para isso.
Jede fertige Aufnahme wird zusätzlich in deinen Google-Drive-Ordner „IPVIO Stream Sync“ hochgeladen, nur im WLAN oder LAN. Die Aufnahme bleibt auf dem Gerät; sie wird nie automatisch gelöscht. Aufnahmen sind groß und brauchen Platz in deinem Drive.¦Cada gravação concluída também é enviada para a sua pasta “JMTV Sync” no Google Drive, apenas no Wi-Fi ou cabo. A gravação continua no aparelho e nunca é apagada automaticamente. Gravações são grandes e ocupam espaço no seu Drive.
Startseite (Starttab, Autostart)¦Tela inicial (aba inicial, início automático)
Bildschirmrand einstellen (Kalibrierung)¦Ajustar margens da tela (calibração)
Startseite anpassen (Reihen und Widgets)¦Personalizar tela inicial (fileiras e widgets)
Sports Hub öffnen¦Abrir Central de Esportes
# Rebrand completo para JMTV (sobrescreve todas as menções a IPVIO em PT-BR)
IPVIO¦JMTV
IPVIO Navy¦JMTV Navy
Über IPVIO Stream¦Sobre o JMTV
IPVIO Stream startet automatisch, sobald der Fernseher oder die Box hochgefahren ist.¦O JMTV inicia automaticamente assim que a TV ou TV Box ligar.
IPVIO Diagnose¦Diagnóstico JMTV
IPVIO Stream · Version¦JMTV · Versão
IPVIO Stream · Version ¦JMTV · Versão 
IPVIO Stream ist ein Player und liefert selbst keine Inhalte. Nutze nur Quellen, für die du eine Berechtigung hast.¦O JMTV é um reprodutor e não fornece nenhum conteúdo. Utilize apenas fontes e listas que você tem autorização para reproduzir.
So schaltest du IPVIO Stream frei – ohne etwas am Fernseher zu tippen:¦Como liberar o JMTV sem digitar nada na TV:
Trage die Adresse einer kleinen Datei update.json ein, die du selbst bereitstellst: {"versionCode": 2, "versionName": "1.1", "apk": "ipvio.apk"}. Die neue APK muss mit demselben Schlüssel signiert sein wie die installierte, sonst lehnt Android sie ab.¦Insira o endereço de um arquivo update.json próprio: {"versionCode": 2, "versionName": "1.1", "apk": "JMTV.apk"}. O novo APK precisa ser assinado com a mesma chave do app instalado.
IPVIO Stream ist freie Software unter der GNU General Public License v3 (GPL-3.0). Verwendete Bibliotheken: AndroidX/Jetpack Compose, Media3 (Apache 2.0), OkHttp, Coil (Apache 2.0), Jellyfin FFmpeg-Decoder (GPL-3.0), Schriften Outfit und Inter (SIL Open Font License).¦O JMTV é um software livre sob a licença GNU GPL v3 (GPL-3.0). Bibliotecas utilizadas: AndroidX/Jetpack Compose, Media3 (Apache 2.0), OkHttp, Coil (Apache 2.0), decodificador Jellyfin FFmpeg (GPL-3.0), fontes Outfit e Inter (SIL OFL).
Unterstütze IPVIO Stream¦Apoie o JMTV
IPVIO Stream ist nur ein Abspielgerät. Die App liefert selbst keine Sender, Filme, Serien und keine Playlist. Den Link oder die Zugangsdaten bekommst du von deinem IPTV-Anbieter oder aus deiner eigenen Quelle. Wir können dir keinen Link nennen.¦O JMTV é apenas um reprodutor de mídia. O app não disponibiliza nem vende canais, listas ou conteúdos. Você deve utilizar seus próprios acessos.
Berechtigung fehlt noch. Bitte „Einstellung öffnen“ wählen und IPVIO Stream erlauben.¦Permissão pendente. Selecione “Abrir configurações” e autorize o JMTV.
IPVIO Stream is free, ad-free and open source (GPL-3.0). Donations are voluntary and do not unlock any features.¦O JMTV é gratuito, sem anúncios e de código aberto (GPL-3.0).
Kennung: IPVIO¦Identificação: JMTV
"""
