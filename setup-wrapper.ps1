# Generate missing Gradle wrapper files using the locally cached Gradle 8.9 distribution.
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
$gradleHome = if ($env:GRADLE_USER_HOME) { $env:GRADLE_USER_HOME } else { Join-Path $HOME '.gradle' }
$cache = Join-Path $gradleHome 'wrapper\dists'
$exe = $null
if (Test-Path $cache) {
    $exe = Get-ChildItem -Path $cache -Filter gradle.bat -Recurse -File -ErrorAction SilentlyContinue |
        Where-Object { $_.FullName -match '[\\/]gradle-8\.9[\\/]bin[\\/]gradle\.bat$' } |
        Select-Object -First 1 -ExpandProperty FullName
}
if (-not $exe) {
    $cmd = Get-Command gradle.bat -ErrorAction SilentlyContinue
    if ($cmd) { $exe = $cmd.Source }
}
if (-not $exe) { throw 'Gradle 8.9 was not found. Install Gradle 8.9 or generate a wrapper from Android Studio using a trusted distribution.' }
$version = & $exe --version | Out-String
if ($LASTEXITCODE -ne 0 -or $version -notmatch '(?m)^Gradle 8\.9\s*$') { throw 'Gradle 8.9 is required. Check JAVA_HOME (JDK 17 or 21) and the Gradle distribution.' }
& $exe wrapper --gradle-version 8.9 --distribution-type bin
if ($LASTEXITCODE -ne 0) { throw 'Wrapper generation failed. Check Java, Gradle and SDK settings.' }
Write-Host 'Gradle wrapper generated. Review and commit gradlew, gradlew.bat and gradle/wrapper/gradle-wrapper.jar.'
