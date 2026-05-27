# =============================================
# deploy.ps1 - Nomina Auto Deploy
# =============================================

$PROYECTO    = "C:\Users\Malguz\Downloads\Nomina\Nomina"
$TOMCAT      = "C:\PG\apache-tomcat-10.1.54"
$JAVA_HOME   = "C:\PG\jdk-21\jdk-21.0.10"
$WAR_ORIGEN  = "$PROYECTO\target\Nomina.war"
$WAR_DESTINO = "$TOMCAT\webapps\Nomina.war"

$env:JAVA_HOME     = $JAVA_HOME
$env:CATALINA_HOME = $TOMCAT

Write-Host "`n[1/4] Compilando proyecto..." -ForegroundColor Cyan
Set-Location $PROYECTO
mvn clean package -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n[ERROR] Fallo la compilacion. Revisa los errores arriba." -ForegroundColor Red
    exit 1
}

Write-Host "`n[2/4] Matando Tomcat si esta corriendo..." -ForegroundColor Cyan
$pid8080 = (netstat -ano | findstr :8080 | Select-String "LISTENING" | ForEach-Object { ($_ -split '\s+')[-1] } | Select-Object -First 1)
if ($pid8080) {
    taskkill /PID $pid8080 /F | Out-Null
    Write-Host "Proceso $pid8080 terminado." -ForegroundColor Yellow
    Start-Sleep -Seconds 2
} else {
    Write-Host "Tomcat no estaba corriendo." -ForegroundColor Yellow
}

Write-Host "`n[3/4] Copiando WAR a Tomcat..." -ForegroundColor Cyan
Copy-Item $WAR_ORIGEN $WAR_DESTINO -Force
Write-Host "WAR copiado OK." -ForegroundColor Green

Write-Host "`n[4/4] Arrancando Tomcat..." -ForegroundColor Cyan
Start-Process -FilePath "$TOMCAT\bin\catalina.bat" -ArgumentList "run" -NoNewWindow

Write-Host "`nListo! Abre: http://localhost:8080/Nomina/" -ForegroundColor Green
