# IMDB Automation Test

This project contains automated regression tests for IMDB website functionality using Gradle, Selenide, Java 17, TestNG, and Allure reporting.

## Test Scenario

The automated test performs the following steps:
1. Open imdb.com
2. Search for "QA" with the search bar
3. When dropdown opens, save the name of the first title
4. Click on the first title
5. Verify that page title matches the one saved from the dropdown
6. Verify there are more than 3 members in the "top cast section"
7. Click on the 3rd profile in the "top cast section"
8. Verify that correct profile have opened

## Technology Stack

- **Java 17** - Programming language
- **Gradle 8.4** - Build tool
- **Selenide 7.0.4** - Web automation framework
- **TestNG 7.8.0** - Testing framework
- **Allure 2.24.0** - Test reporting
- **WebDriverManager 5.6.2** - WebDriver management

## Prerequisites

1. **Java 17** - Make sure Java 17 is installed and JAVA_HOME is set
   - **macOS**: Install via Homebrew: `brew install openjdk@17`
   - **Windows**: Download from [Oracle](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or [OpenJDK](https://adoptium.net/)
   - **Linux**: Install via package manager: `sudo apt install openjdk-17-jdk` (Ubuntu/Debian)
   - Set JAVA_HOME: `export JAVA_HOME=/usr/lib/jvm/java-17-openjdk` (adjust path as needed)
2. **Chrome Browser** - The tests are configured to run on Chrome
3. **Git** - For cloning the repository

## Project Structure

```
imdb-automation-test/
├── build.gradle                           # Gradle build configuration
├── gradlew                                # Gradle wrapper script
├── gradle/wrapper/                        # Gradle wrapper files
├── src/test/java/com/imdb/automation/
│   ├── config/
│   │   └── BaseTest.java                  # Base test configuration
│   ├── pages/
│   │   ├── ImdbHomePage.java             # Home page object
│   │   ├── MovieDetailsPage.java         # Movie details page object
│   │   └── ActorProfilePage.java         # Actor profile page object
│   └── tests/
│       └── ImdbSearchTest.java           # Main test class
└── src/test/resources/
    ├── testng.xml                        # TestNG suite configuration
    └── selenide.properties               # Selenide configuration
```

## Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd imdb-automation-test
   ```

2. **Verify Java 17 installation:**
   ```bash
   java -version
   ```

3. **Make gradlew executable (on Unix/Mac):**
   ```bash
   chmod +x gradlew
   ```

## Running Tests

### Run all tests:
```bash
./gradlew test
```

### Run tests with Allure report generation:
```bash
./gradlew test generateAllureReport
```

### Serve Allure report (opens in browser):
```bash
./gradlew test serveAllureReport
```

### Run specific test class:
```bash
./gradlew test --tests "com.imdb.automation.tests.ImdbSearchTest"
```

## Configuration Options

### Browser Configuration
Edit `src/test/resources/selenide.properties` to modify browser settings:
- `selenide.browser=chrome` - Browser type
- `selenide.headless=false` - Run in headless mode
- `selenide.browserSize=1920x1080` - Browser window size
- `selenide.timeout=10000` - Element wait timeout

### Test Configuration
Edit `src/test/resources/testng.xml` to modify test suite configuration.

## Reports

### Test Results
- **Console Output**: Real-time test execution logs
- **Gradle Reports**: Available in `build/reports/tests/test/index.html`
- **Allure Reports**: Generated in `build/allure-results/` and served via `serveAllureReport` task

### Allure Features
- Step-by-step test execution
- Screenshots on failures
- Detailed test descriptions
- Test categorization with Epic/Feature/Story annotations
- Severity levels for test prioritization

## Troubleshooting

### Common Issues

1. **Java Version Issues:**
   - Ensure Java 17 is installed and JAVA_HOME is properly set
   - Check with: `java -version` and `echo $JAVA_HOME`

2. **Chrome Driver Issues:**
   - WebDriverManager automatically handles Chrome driver
   - Ensure Chrome browser is installed and up to date

3. **Test Failures:**
   - Check if IMDB website structure has changed
   - Verify internet connection
   - Review Allure reports for detailed failure information

4. **Permission Issues (Mac/Linux):**
   ```bash
   chmod +x gradlew
   ```

### Debug Mode
To run tests with more verbose output:
```bash
./gradlew test --info
```

## CI/CD Integration

This project can be easily integrated with CI/CD pipelines:

### GitHub Actions Example:
```yaml
- name: Run Tests
  run: ./gradlew test
  
- name: Generate Allure Report
  run: ./gradlew generateAllureReport
  
- name: Publish Test Results
  uses: actions/upload-artifact@v3
  with:
    name: allure-results
    path: build/allure-results/
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request
