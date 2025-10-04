package com.imdb.automation.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Base test class that provides common setup and teardown functionality
 */
public abstract class BaseTest {

    @BeforeSuite
    public void setupSuite() {
        // Setup WebDriver Manager
        WebDriverManager.chromedriver().setup();
        
        // Configure Selenide
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.timeout = 10000;
        Configuration.pageLoadTimeout = 30000;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;
        Configuration.reportsFolder = "build/reports/tests";
        
        // Add Allure listener for Selenide
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
            .screenshots(true)
            .savePageSource(false));
    }

    @BeforeMethod
    public void setupTest() {
        // Any test-specific setup can be added here
    }

    @AfterMethod
    public void teardownTest() {
        // Close browser after each test
        closeWebDriver();
    }
}
