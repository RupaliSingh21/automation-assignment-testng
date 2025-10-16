# Automation Assignment - TestNG (Playwright + RestAssured)

## Overview
This project implements the assignment's three use-cases using Java, Playwright (UI), RestAssured (API), and TestNG as the test runner. Browser runs in **visible** mode (Chromium).

**Included tests**
1. Message Box Task (UI) - https://demoqa.com/alerts
2. Form with Upload Flow (UI) - https://demoqa.com/text-box and https://demoqa.com/upload-download
3. Learning Instance API Flow (API) - https://reqres.in/api

## Prerequisites
- Java 17+ (JDK)
- Maven 3.6+
- Eclipse IDE (or any IDE supporting Maven projects)


## Importing into Eclipse
1. Extract the ZIP file `automation-assignment-testng.zip`.
2. In Eclipse: File → Import → Maven → Existing Maven Projects.
3. Select the extracted folder `automation-assignment-testng` and finish.
4. Let Eclipse resolve and download Maven dependencies.

## Install Playwright browsers
Playwright requires browser binaries. From project root run:
```
mvn -Dplaywright.install=true test-compile
```
This will download Chromium, Firefox, and WebKit. Only Chromium is used by default.

## Run tests

### From Eclipse
- Right-click `testng.xml` → Run As → TestNG Suite

### From command line
- Run the full suite:
```
mvn test -DsuiteXmlFile=testng.xml
```

# Note
- Based on my knowledge, I have written all the executable tests. Some steps mentioned in the documentation may be missing because I was not able to find the exact matching URL that performs all the steps listed.
- The test LearningInstanceApiTest will return 401 Unauthorized until a valid API key is provided.