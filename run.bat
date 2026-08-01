@echo off
setlocal
set PROJECT_ROOT=%~dp0
cd /d "%PROJECT_ROOT%"
set JAVAC_PATH="C:\Program Files\Java\jdk-23\bin\javac.exe"
set JAVA_PATH="C:\Program Files\Java\jdk-23\bin\java.exe"
if not exist %JAVAC_PATH% set JAVAC_PATH=javac
if not exist %JAVA_PATH% set JAVA_PATH=java
if not exist out mkdir out
%JAVAC_PATH% -d out src\app\ans.java src\dao\TransactionDAO.java src\service\BankService.java src\model\Transaction.java src\util\DBConnection.java
if errorlevel 1 exit /b %errorlevel%
%JAVA_PATH% -cp "out;src\lib\postgresql-42.7.7.jar" app.ans
