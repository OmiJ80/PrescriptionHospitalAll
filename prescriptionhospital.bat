@echo off
title Prescription Hospital Launcher

echo ===================================================
echo      Prescription Hospital System Launcher
echo ===================================================

echo.
echo [1/2] Starting Backend Server...
cd backend
if exist mvnw.cmd (
    start "Hospital Backend" mvnw.cmd spring-boot:run
) else (
    echo mvnw.cmd not found, trying global mvn...
    start "Hospital Backend" mvn spring-boot:run
)
cd ..

echo.
echo Waiting for backend to initialize (15 seconds)...
timeout /t 15 /nobreak >nul

echo.
echo [2/2] Starting Frontend Application...
cd frontend
start "Hospital Frontend" npm start
cd ..

echo.
echo ===================================================
echo System started!
echo Backend running on: http://localhost:8081
echo Frontend running on: http://localhost:3002
echo.
echo Note: Close the pop-up windows to stop the servers.
echo ===================================================
pause
