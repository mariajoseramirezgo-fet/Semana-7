@echo off
echo ===========================================
echo   EJECUTANDO APLICACION DE BUSQUEDAS
echo ===========================================
echo.

REM Intentar compilar y ejecutar con Maven Wrapper
echo Compilando el proyecto...
call .\mvnw.cmd clean compile -q

if %errorlevel% neq 0 (
    echo Error al compilar el proyecto.
    echo.
    echo Posibles soluciones:
    echo 1. Configura JAVA_HOME apuntando a tu instalacion de JDK
    echo 2. Asegurate de tener Java 17 instalado
    echo 3. Verifica que Maven este funcionando correctamente
    pause
    exit /b 1
)

echo Compilacion exitosa. Ejecutando la aplicacion...
echo.
call .\mvnw.cmd spring-boot:run -q

pause
