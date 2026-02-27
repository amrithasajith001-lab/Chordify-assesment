# OrangeHRM Selenium Java Automation Framework

## Project Overview
This repository contains a professional Selenium-based automation framework for the OrangeHRM demo application. The framework is designed using the **Page Object Model (POM)** design pattern with **Selenium WebDriver**, **Java**, and **TestNG**.

## Tools & Technologies
- **Language**: Java 17
- **Automation Tool**: Selenium WebDriver
- **Test Framework**: TestNG
- **Build Tool**: Maven
- **Driver Management**: WebDriverManager
- **Design Pattern**: Page Object Model (POM) with PageFactory

## Project Structure
```
src/main/java
    ├── base
    │   └── BaseTest.java        # Driver initialization and common utilities
    └── pages
        ├── LoginPage.java       # Login page locators and actions
        ├── DashboardPage.java   # Navigation and dashboard elements
        ├── LeavePage.java       # Applying leave
        ├── MyLeavePage.java     # Verifying personal leave status
        ├── LeaveListPage.java   # Administrative leave list for approval
        └── RecruitmentPage.java # Recruitment module actions
src/test/java
    └── tests
        ├── LeaveApplyE2ETest.java    # Scenario 1 - Apply Leave
        ├── LeaveApprovalE2ETest.java # Scenario 2 - Leave Approval Workflow
        └── RecruitmentE2ETest.java    # Scenario 3 - Recruitment End-to-End
pom.xml                           # Project dependencies and plugins
testng.xml                        # Test suite execution configuration
```

## Prerequisites
- Java JDK 17 or higher
- Apache Maven
- Chrome Browser (WebDriverManager will handle the driver binary)

## Setup Instructions
1. Clone the repository or extract the project files.
2. Ensure Maven is installed and added to your system path.
3. Open the project in your favorite IDE (IntelliJ IDEA, Eclipse, etc.).
4. Run `mvn install` to download dependencies.

## How to Run Tests
### Option 1: Using Maven
Execute all tests defined in `testng.xml` from the command line:
```bash
mvn test
```

### Option 2: Using TestNG XML directly
Right-click on `testng.xml` in your IDE and select **Run**.

## Assumptions & Limitations
- **Environment**: Tested on the OrangeHRM Open Source Demo (`https://opensource-demo.orangehrmlive.com/`).
- **Browser**: Configured to run on Chrome by default.
- **Data**: Uses hardcoded test data (dates, names) suitable for the demo environment.
- **Headless Mode**: Currently runs in headed mode for visibility, but can be easily toggled in `BaseTest`.
- **Timing**: Relies on `WebDriverWait` for synchronization; performance depends on the demo site's responsiveness.
