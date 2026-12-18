# Hybrid Mobile (Appium) & API Test Automation Framework (Java)

[![Mobile & API Test Suite CI](https://github.com/chermandurai/appium-cucumber-restassured-java/actions/workflows/ci.yml/badge.svg)](https://github.com/chermandurai/appium-cucumber-restassured-java/actions/workflows/ci.yml)

A clean, modular mobile test automation framework combining **Appium 9 (Java Client)**, **Cucumber BDD**, and **REST Assured** on **Java 17** and **JUnit 5**.

> **Note:** Update the GitHub username in the CI badge URL above (`chermandurai`) if your repository is hosted under a different handle.

---

## Architecture & Key Design Decisions

- **Unified BDD Layer:** Gherkin feature files (`@mobile`, `@android`, `@api` tags) let mobile UI and REST API validations run together or independently from a single test runner.
- **Page Object Model (POM) with Explicit Waits:** Mobile locators (`AppiumBy`) and synchronization logic are encapsulated inside dedicated Screen Objects (`SampleAppHomeScreen`) using `WebDriverWait`.
- **Thread-Safe Appium Driver Lifecycle:** `AppiumDriverManager` manages `AndroidDriver` instances using `ThreadLocal<AppiumDriver>`, ready for parallel device execution.
- **Centralized Configuration with CLI Overrides:** `ConfigReader` reads Appium server URL, device capabilities, app path, and API base URL from `config.properties` with runtime `-D` Maven overrides.
- **Automated Failure Diagnostics:** Cucumber `@After("@mobile")` hooks capture and embed PNG screenshots into execution reports on any mobile scenario failure.
- **HTML & JSON Reporting:** Generates native Cucumber HTML and JSON reports (`target/cucumber-reports/`) alongside JUnit Surefire reports.
- **CI/CD Ready:** Pre-configured with GitHub Actions to run `@api` smoke checks on Ubuntu on every `push` and `pull_request` (easily extendable to Android Emulator / BrowserStack / Sauce Labs).

---

## Tech Stack

| Layer | Technology / Library |
| :--- | :--- |
| Language & Build | Java 17, Apache Maven |
| Mobile Automation | Appium Java Client 9.3.0 (UiAutomator2) |
| API Automation | REST Assured 5.5.0 |
| BDD & Execution Engine | Cucumber 7.20.1, JUnit 5 Platform Suite |
| Reporting | Cucumber HTML/JSON Reporter, Maven Surefire |
| CI/CD | GitHub Actions |

---

## Project Structure

```text
appium-cucumber-restassured-java/
├── .github/
│   └── workflows/
│       └── ci.yml                          # GitHub Actions CI pipeline
├── .gitignore
├── pom.xml                                 # Maven dependencies & Surefire plugin config
├── README.md
└── src/
    └── test/
        ├── java/
        │   └── com/example/
        │       ├── api/
        │       │   └── ApiClient.java              # Reusable REST Assured HTTP client
        │       ├── config/
        │       │   └── ConfigReader.java           # Property & CLI override loader
        │       ├── driver/
        │       │   └── AppiumDriverManager.java    # ThreadLocal AppiumDriver lifecycle
        │       ├── hooks/
        │       │   └── TestHooks.java              # @mobile setup, screenshot on failure, teardown
        │       ├── screens/
        │       │   └── SampleAppHomeScreen.java    # Mobile Screen Object Model class
        │       ├── runners/
        │       │   └── CucumberTestRunner.java     # JUnit 5 Platform suite runner
        │       └── steps/
        │           └── AutomationSteps.java        # Step definitions for Mobile & API flows
        └── resources/
            ├── config.properties                   # Appium capabilities & API settings
            └── features/
                └── mobile_and_api.feature          # Gherkin BDD scenarios (@mobile & @api)
```

---

## Getting Started

### Prerequisites
- **Java JDK 17+**
- **Apache Maven 3.8+**
- **Node.js & Appium 2.x** (`npm install -g appium && appium driver install uiautomator2`) for `@mobile` tests
- **Android Emulator** or a connected Android device with USB Debugging enabled

### Run Tests Locally

```bash
# Run API smoke tests only (no emulator required)
mvn test -Dcucumber.filter.tags="@api"

# Start Appium server in a separate terminal
appium

# Run mobile UI scenarios (Android)
mvn test -Dcucumber.filter.tags="@mobile"

# Run with custom Appium server URL or device name
mvn test -Dcucumber.filter.tags="@mobile" -Dappium.server.url=http://127.0.0.1:4723 -Ddevice.name="Pixel_8_API_34"
```

### View Test Reports
After execution, open `target/cucumber-reports/cucumber.html` in any browser to inspect step-by-step results and embedded failure screenshots.
