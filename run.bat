@echo off
setlocal

pushd "%~dp0"
call compile.bat
if errorlevel 1 (
    exit /b 1
)
java Main
popd
