@echo off
setlocal

pushd "%~dp0"
javac -encoding UTF-8 *.java
if errorlevel 1 (
    popd
    exit /b 1
)
popd
