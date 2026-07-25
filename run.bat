@echo off
echo ==============================================
echo Compiling Car Parking System Console Application...
echo ==============================================
if not exist bin mkdir bin
javac -d bin src/*.java
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    exit /b %ERRORLEVEL%
)

echo.
echo ==============================================
echo Running Car Parking System Console Application...
echo Press Ctrl+C to terminate the program.
echo ==============================================
java -cp bin Main
