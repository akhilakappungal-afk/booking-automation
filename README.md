# Booking.com Automation (Selenium + Java + TestNG)
This repository is a beginner-friendly Selenium Java automation project targeting booking.com.
It demonstrates a small but solid Page Object Model (POM), TestNG test runner, WebDriverManager for driver management, and basic reporting via screenshots on failure.
## Structure
- src/main/java/pages - Page classes (HomePage, SearchResultsPage)
- src/main/java/utils - DriverFactory
- src/test/java/tests - Test classes and BaseTest
- pom.xml - Maven build
## Prerequisites
- Java 11+
- Maven 3.6+
## Run tests
```
mvn test
```