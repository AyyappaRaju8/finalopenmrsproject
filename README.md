# OpenMRS Appointment Scheduling Automation

A Java-based UI automation project that tests key workflows in the OpenMRS demo application. The suite uses Selenium WebDriver, Cucumber, TestNG, Apache POI, and Maven.

## Covered Workflows

- OpenMRS login and location selection
- Navigation to Appointment Scheduling
- Opening the Manage Provider Blocks page
- Viewing and selecting appointment service types
- Selecting Month, Week, and Day calendar views
- Creating appointment blocks with valid time ranges
- Blocking invalid appointment time ranges
- Attempting to create appointment blocks with past dates

## Technology Stack

- Java
- Maven
- Selenium WebDriver
- Cucumber BDD / Gherkin
- TestNG
- JUnit
- Apache POI for Excel test data
- Cucumber HTML and TestNG reports
- Extent Reports and Log4j

## Project Structure

```text
New folder (2)/openmrs/
├── pom.xml
├── src/
│   ├── main/java/com/hospital/utils/
│   └── test/
│       ├── java/com/hospital/
│       │   ├── hooks/
│       │   ├── pageobjects/
│       │   ├── runners/
│       │   └── stepdefinitions/
│       └── resources/
│           ├── features/
│           ├── config/
│           └── testdata/
├── target/                 # Generated Maven and Cucumber output
└── test-output/            # Generated TestNG reports
```

## Prerequisites

- JDK 8 or later
- Maven 3.x
- Google Chrome
- ChromeDriver compatible with the installed Chrome version
- ChromeDriver available on the system `PATH`
- Internet access to the OpenMRS demo environment

## OpenMRS Test Environment

Demo website:

<https://o2.openmrs.org/openmrs/login.htm>

Test credentials used by the suite:

- Username: `admin`
- Password: `Admin123`
- Location: `Inpatient Ward`

These credentials are specific to the public OpenMRS demo environment and may change.

## Running the Project

The Maven project is in the nested `New folder (2)/openmrs` directory.

```bash
cd "New folder (2)/openmrs"
mvn test -Dtest=com.hospital.runners.TestNGRunner
```

Cucumber reports are generated at:

```text
target/cucumber-reports.html
```

TestNG reports are generated in:

```text
test-output/
```

## Test Data

Excel test data is stored under:

```text
src/test/resources/testdata/TestData.xlsx
```

The suite uses Apache POI to read valid and invalid time values from the spreadsheet.

## Framework Design

- **Feature files** describe scenarios in Gherkin format.
- **Step definitions** connect BDD steps to Java actions.
- **Page Objects** encapsulate locators and interactions for OpenMRS pages.
- **TestNGRunner** uses Cucumber TestNG integration to discover and execute scenarios.
- **Dynamic XPath** is used for calendar dates and UI elements that depend on runtime values.
- **Generated reports** capture scenario status and failures.

## Known Limitations

- Some helper and Page Object classes are not yet fully implemented.
- Several locators depend on the demo application's current structure and may require updates.
- Browser setup and teardown are currently embedded in the automation flow rather than centralized in Cucumber hooks.
- The demo environment is external and test behavior can vary with application changes.
- The repository includes previously generated build and report files.

## Potential Improvements

- Add robust WebDriver setup and teardown
- Replace fixed waits with Selenium explicit waits
- Add WebDriverManager for automatic ChromeDriver setup
- Centralize configuration and credentials safely
- Remove hardcoded test values
- Add CI execution with GitHub Actions
- Add screenshots and detailed failure attachments
- Remove generated output folders from source control
