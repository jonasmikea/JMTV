(() => {
  // Interactive TV preview tabs
  const stageTabs = Array.from(document.querySelectorAll('.stage-tab'));
  const stagePanels = Array.from(document.querySelectorAll('.tv-panel'));

  function activateStage(tab) {
    const id = tab.getAttribute('aria-controls');
    stageTabs.forEach((t) => {
      const on = t === tab;
      t.classList.toggle('active', on);
      t.setAttribute('aria-selected', String(on));
    });
    stagePanels.forEach((p) => {
      const on = p.id === id;
      p.hidden = !on;
      p.classList.toggle('active', on);
    });
  }

  stageTabs.forEach((tab, idx) => {
    tab.addEventListener('click', () => activateStage(tab));
    tab.addEventListener('keydown', (e) => {
      if (e.key === 'ArrowRight') {
        e.preventDefault();
        const next = stageTabs[(idx + 1) % stageTabs.length];
        next.focus();
        activateStage(next);
      } else if (e.key === 'ArrowLeft') {
        e.preventDefault();
        const prev = stageTabs[(idx - 1 + stageTabs.length) % stageTabs.length];
        prev.focus();
        activateStage(prev);
      }
    });
  });

  // Install platform tabs
  const instTabs = Array.from(document.querySelectorAll('.install-tab'));
  const instPanels = Array.from(document.querySelectorAll('.install-panel'));
  instTabs.forEach((tab) => {
    tab.addEventListener('click', () => {
      const id = tab.getAttribute('aria-controls');
      instTabs.forEach((t) => {
        const on = t === tab;
        t.classList.toggle('active', on);
        t.setAttribute('aria-selected', String(on));
      });
      instPanels.forEach((p) => { p.hidden = p.id !== id; });
    });
  });

  // Copy direct APK link
  document.querySelectorAll('[data-copy-target]').forEach((btn) => {
    btn.addEventListener('click', async () => {
      const target = document.getElementById(btn.getAttribute('data-copy-target'));
      if (!target) return;
      const original = btn.textContent;
      try {
        await navigator.clipboard.writeText(target.textContent.trim());
        btn.textContent = 'Link copiado!';
      } catch {
        const range = document.createRange();
        range.selectNodeContents(target);
        const sel = window.getSelection();
        sel.removeAllRanges();
        sel.addRange(range);
        btn.textContent = 'Link selecionado';
      }
      setTimeout(() => { btn.textContent = original; }, 2200);
    });
  });

  // Live GitHub Releases metadata (always reflects the newest published JMTV release)
  const API = 'https://api.github.com/repos/jonasmikea/JMTV/releases/latest';
  fetch(API, { headers: { Accept: 'application/vnd.github+json' } })
    .then((r) => (r.ok ? r.json() : null))
    .then((rel) => {
      if (!rel || !rel.tag_name) return;
      const version = rel.tag_name;
      document.querySelectorAll('[data-version-label]').forEach((el) => { el.textContent = version; });
      const pill = document.querySelector('[data-version-pill]');
      if (pill) pill.textContent = `Versão oficial ${version}`;
      const title = document.querySelector('[data-release-title]');
      if (title) title.textContent = rel.name || `JMTV ${version}`;

      if (rel.published_at) {
        const dt = new Date(rel.published_at);
        const fmt = new Intl.DateTimeFormat('pt-BR', { day: '2-digit', month: 'long', year: 'numeric' }).format(dt);
        const dateEl = document.querySelector('[data-release-date]');
        if (dateEl) dateEl.textContent = `Publicada em ${fmt}`;
      }

      const apk = (rel.assets || []).find((a) => a.name && a.name.toLowerCase().endsWith('.apk'));
      if (apk) {
        if (apk.size) {
          const mb = (apk.size / (1024 * 1024)).toFixed(1).replace('.', ',') + ' MB';
          document.querySelectorAll('[data-apk-size]').forEach((el) => { el.textContent = mb; });
        }
        if (apk.browser_download_url) {
          document.querySelectorAll('[data-download-link]').forEach((a) => {
            a.setAttribute('href', apk.browser_download_url);
          });
        }
      }

      if (rel.body) {
        const lines = rel.body
          .split(/\r?\n/)
          .map((l) => l.trim())
          .filter((l) => l && !l.startsWith('#'))
          .map((l) => l.replace(/^[-*]\s+/, '').replace(/\*\*(.*?)\*\*/g, '$1').replace(/`([^`]+)`/g, '$1'))
          .slice(0, 6);
        const list = document.querySelector('[data-release-notes]');
        if (list && lines.length > 0) {
          list.innerHTML = '';
          lines.forEach((line) => {
            const li = document.createElement('li');
            li.textContent = line;
            list.appendChild(li);
          });
        }
      }
    })
    .catch(() => {
      // Keeps clean static fallback values when offline or rate-limited
    });
})();
