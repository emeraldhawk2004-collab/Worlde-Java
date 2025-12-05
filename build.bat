@echo off
echo Cleaning old build...
if exist build\classes rmdir /s /q build\classes
mkdir build\classes\java\main

echo Compiling sources...
javac -d build\classes\java\main src\main\java\*.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)

echo Build successful. To run, use:
echo   java -cp build\classes\java\main teagan_hawkins_project.game
