# QA Taller — Java 17 + Maven + JUnit + GitHub Actions

[![CI](https://github.com/motola720/qa-taller/actions/workflows/ci.yml/badge.svg)](https://github.com/motola720/qa-taller/actions/workflows/ci.yml)

Proyecto base para practicar integración continua, pruebas unitarias y publicación de reportes HTML.

---

## 👷 Requisitos y verificación (Windows CMD)

- Java **17** (JDK), Maven **3.9.11**, Git

```bat
java -version
javac -version
where java
where javac
echo %JAVA_HOME%

mvn -v
where mvn
echo %MAVEN_HOME%

git --version
where git


estructura del proyecto
qa-taller/
├─ pom.xml
├─ src/
│  ├─ main/java/com/empresa/app/Calculator.java
│  └─ test/java/com/empresa/app/CalculatorTest.java
└─ .github/workflows/ci.yml

en uso local compila y ejecuta pruebas generada en reporte html
mvn -q clean verify
mvn -q surefire-report:report
start "" "%CD%\target\site\surefire-report.html"

comandos git usados
git init
git branch -M main
git add .
git commit -m "chore: proyecto base Maven + JUnit y reporte HTML"
git remote add origin https://github.com/motola720/qa-taller.git
git push -u origin main

