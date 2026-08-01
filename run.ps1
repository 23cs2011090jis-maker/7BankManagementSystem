$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectRoot

$javacPath = if (Test-Path 'C:\Program Files\Java\jdk-23\bin\javac.exe') { 'C:\Program Files\Java\jdk-23\bin\javac.exe' } else { 'javac' }
$javaPath = if (Test-Path 'C:\Program Files\Java\jdk-23\bin\java.exe') { 'C:\Program Files\Java\jdk-23\bin\java.exe' } else { 'java' }

if (!(Test-Path out)) { New-Item -ItemType Directory out | Out-Null }
& $javacPath -d out src\app\ans.java src\dao\TransactionDAO.java src\service\BankService.java src\model\Transaction.java src\util\DBConnection.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& $javaPath -cp "out;src\lib\postgresql-42.7.7.jar" app.ans
