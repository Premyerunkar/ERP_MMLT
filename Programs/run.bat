@echo off
title My JavaFX App Runner

:: --- UPDATE THESE THREE PATHS ---

:: 1. The path to your Java JDK (The one we just found)
set JDK_BIN="C:\Program Files\Java\jdk-21.0.10\bin"

:: 2. The path to your JavaFX 'lib' folder (on your C: drive)
set FX_LIB="C:\javafx-sdk-21.0.2\lib"

:: 3. The folder where your .java file is located
set PROJECT_DIR="C:\Users\raj.kumar\Desktop\prem\Programs"

:: --- DO NOT CHANGE THE CODE BELOW ---

echo Compiling...
%JDK_BIN%\javac --module-path %FX_LIB% --add-modules javafx.controls,javafx.fxml %PROJECT_DIR%\LoginPage.java

echo.
echo Running...
%JDK_BIN%\java --module-path %FX_LIB% --add-modules javafx.controls,javafx.fxml -cp %PROJECT_DIR% LoginPage

pause