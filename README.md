# Sandbox API Automation Test Suite

## Project Overview
This project implements automated API testing for the Category Details API. The test suite is built using openjdk with Rest Assured and JUnit 5 to validate key acceptance criteria and ensure API reliability.

## API Endpoint
The following endpoint is tested in this suite:
```
https://api.tmsandbox.co.nz/v1/Categories/6327/Details.json?catalogue=false
```

## Acceptance Criteria
The automated tests verify the following requirements:

1. **Category Name Validation**: Confirms that the category name is correctly returned as "Carbon credits"
2. **Relist Capability**: Validates that the `CanRelist` attribute is set to `true`
3. **Promotion Details**: Ensures the Promotions element named "Gallery" contains the description "Good position in category"

## Technology Stack
The project utilizes the following technologies:

- **OpenJDK v24.0.1** - Core programming language
- **Rest Assured** - API testing framework for RESTful services
- **JUnit 5** - Unit testing framework
- **Maven** - Build automation and dependency management

## Prerequisites
Before running the tests, ensure your environment meets these requirements:
- Open JDK 24 or higher
- Apache Maven 3.6 or higher

## Running the Tests

To execute the test suite, navigate to the project root directory and run the following command:

```bash
mvn test
```

Maven will compile the project, resolve dependencies, and execute all tests. Results will be displayed in the console output.

## Project Structure
```
rest-api-test-automation
│
├── src
│   └── test
│       └── java
│           └── apitest
│               └── CategoryDetailsTests.java
│
├── pom.xml
└── README.md
```

## Test Results
Test execution results include:
- Pass/fail status for the defined acceptance criteria
- Clear assertion messages indicating the reason for failure
- Full request and response details logged when a test fails
- Stack traces to assist with debugging

## Future Enhancements
Potential improvements to consider:
- Additional test coverage for edge cases
- Integration with a CI/CD pipeline
- Test reporting with HTML/XML output
- Parameterized tests for validating multiple categories