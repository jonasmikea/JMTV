param(
    [Parameter(Mandatory = $true)]
    [string]$VersionName,
    [string]$Notes = "Melhorias gerais e correções de estabilidade."
)

$ErrorActionPreference = "Stop"
$repoDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$gradleFile = Join-Path $repoDir "app\build.gradle.kts"
$content = Get-Content $gradleFile -Raw -Encoding UTF8

if ($content -notmatch 'versionCode\s*=\s*(\d+)') {
    throw "Não foi possível ler versionCode em app/build.gradle.kts"
}
$oldCode = [int]$Matches[1]
$newCode = $oldCode + 1

$content = $content -replace 'versionCode\s*=\s*\d+', "versionCode = $newCode"
$content = $content -replace 'versionName\s*=\s*"[^"]+"', "versionName = `"$VersionName`""
Set-Content -Path $gradleFile -Value $content -Encoding UTF8 -NoNewline

$notesDir = Join-Path $repoDir "docs\release-notes"
New-Item -ItemType Directory -Force -Path $notesDir | Out-Null
$notesFile = Join-Path $notesDir "v$VersionName.md"
if (-not (Test-Path $notesFile)) {
    $md = "# JMTV v$VersionName`n`n- $Notes`n"
    Set-Content -Path $notesFile -Value $md -Encoding UTF8
}

Write-Host "Versão atualizada para v$VersionName (versionCode $newCode)"
Write-Host "Notas em: $notesFile"

git -C $repoDir add app/build.gradle.kts $notesFile
git -C $repoDir commit -m "release: bump version to v$VersionName (code $newCode)"
git -C $repoDir checkout main
git -C $repoDir merge --no-ff dev -m "Merge dev: release v$VersionName"
git -C $repoDir push origin main
git -C $repoDir push origin dev
git -C $repoDir checkout dev

Write-Host ""
Write-Host "=========================================================="
Write-Host "  Release v$VersionName enviada para o GitHub!"
Write-Host "  O GitHub Actions vai compilar, assinar o JMTV.apk,"
Write-Host "  gerar update.json e publicar a Release automaticamente."
Write-Host "  Todos os usuários com JMTV receberão o aviso no app!"
Write-Host "=========================================================="
