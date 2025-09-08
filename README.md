# Selenium JUnit 4 Test Project

A simple Selenium WebDriver test project using JUnit 4 without the Page Factory model. This project demonstrates proper setup and teardown of WebDriver instances using `@Before` and `@After` hooks.

## Features

- **JUnit 4** for test framework
- **Selenium WebDriver** for browser automation
- **WebDriverManager** for automatic driver management
- **Chrome WebDriver** with headless mode support
- **Proper setup/teardown** with `@Before` and `@After` hooks
- **No Page Factory** - direct WebDriver usage
- **Maven** for dependency management

## Prerequisites

- Java 8 or higher
- Maven 3.6 or higher
- Chrome browser installed

## Project Structure

```
selenium-junit4-mcp/
├── pom.xml
├── README.md
└── src/
    └── test/
        └── java/
            └── com/
                └── example/
                    └── selenium/
                        ├── BaseTest.java           # Base class with @Before/@After hooks
                        ├── SeleniumTest.java       # General Selenium tests
                        └── BStackDemoTest.java     # BStackDemo specific tests
```

## Setup

1. **Clone or download** this project to your local machine

2. **Navigate** to the project directory:
   ```bash
   cd selenium-junit4-mcp
   ```

3. **Install dependencies** using Maven:
   ```bash
   mvn clean install
   ```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=SeleniumTest
mvn test -Dtest=BStackDemoTest
```

### Run specific test method
```bash
mvn test -Dtest=SeleniumTest#testBasicNavigation
mvn test -Dtest=BStackDemoTest#testBStackDemoPageTitle
```

### Run tests with verbose output
```bash
mvn test -X
```

## Test Classes and Methods

### BaseTest Class
- **`setUp()`** - Initializes WebDriver and WebDriverWait instances
- **`tearDown()`** - Properly closes WebDriver and cleans up resources

### SeleniumTest Class
1. **`testBasicNavigation()`** - Tests basic navigation and page title verification
2. **`testGoogleSearch()`** - Tests Google search functionality
3. **`testElementInteractions()`** - Tests form element interactions
4. **`testPageSourceAndElements()`** - Tests page source and element presence
5. **`testExceptionHandling()`** - Tests exception handling scenarios

### BStackDemoTest Class
1. **`testBStackDemoPageTitle()`** - Verifies BStackDemo page loads with correct title
2. **`testBStackDemoPageElements()`** - Verifies page elements are present
3. **`testBStackDemoPageContent()`** - Verifies page source contains expected content
4. **`testBStackDemoPageLoadTime()`** - Verifies page loads within reasonable time

## Key Features Explained

### Driver Management
- **`@Before`** method (`setUp()`) initializes the WebDriver and WebDriverWait instances
- **`@After`** method (`tearDown()`) properly closes the WebDriver instance
- **WebDriverManager** automatically downloads and manages ChromeDriver

### Browser Configuration
- Runs in **headless mode** by default (suitable for CI/CD)
- **Maximized window** for better element visibility
- **Implicit wait** of 5 seconds for element location
- **Explicit wait** of 10 seconds for specific conditions

### Test Structure
- Each test method is independent
- Proper setup and cleanup for each test
- No Page Factory - direct WebDriver usage
- Comprehensive assertions and error handling

## Customization

### Running in Non-Headless Mode
To run tests with visible browser window, modify the `setUp()` method in `SeleniumTest.java`:

```java
// Comment out or remove this line:
// options.addArguments("--headless");
```

### Adding More Tests
1. Add new test methods with `@Test` annotation
2. Follow the existing pattern for setup and assertions
3. Use the existing `driver` and `wait` instances

### Changing Browser
To use a different browser (Firefox, Edge), modify the `setUp()` method:

```java
// For Firefox
WebDriverManager.firefoxdriver().setup();
driver = new FirefoxDriver();

// For Edge
WebDriverManager.edgedriver().setup();
driver = new EdgeDriver();
```

## Troubleshooting

### Common Issues

1. **ChromeDriver not found**: WebDriverManager should handle this automatically
2. **Tests fail in headless mode**: Try running without headless mode first
3. **Timeout issues**: Increase wait times in the configuration
4. **Element not found**: Check if the page has loaded completely

### Debug Mode
To debug tests, run without headless mode and add breakpoints in your IDE.

## Dependencies

- **Selenium Java**: 4.15.0
- **JUnit**: 4.13.2
- **WebDriverManager**: 5.6.2
- **Maven Surefire Plugin**: 3.1.2

## License

This project is open source and available under the MIT License.
