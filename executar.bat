@echo off
chcp 65001 > nul
echo ========================================
echo   AGENDA TELEFONICA BST - Java
echo ========================================

echo Compilando...
javac -encoding UTF-8 NoContato.java Resultado.java ArvoreBST.java AgendaTelefonica.java Main.java

if errorlevel 1 (
    echo.
    echo ERRO na compilacao! Verifique se o JDK esta instalado.
    pause
    exit /b 1
)

echo Compilado com sucesso!
echo.
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 Main
