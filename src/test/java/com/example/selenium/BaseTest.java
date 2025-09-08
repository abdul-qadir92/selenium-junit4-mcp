package com.example.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base test class containing common setup and teardown methods for Selenium tests.
 * This class provides the WebDriver and WebDriverWait instances to all test classes.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Setup method that runs before each test method.
     * Initializes the WebDriver and WebDriverWait instances.
     */
    @Before
    public void setUp() {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        
        // Configure Chrome options
        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--headless"); // Run in headless mode for CI/CD
        //options.addArguments("--no-sandbox");
        //options.addArguments("--disable-dev-shm-usage");
        //options.addArguments("--disable-gpu");
        //options.addArguments("--window-size=1920,1080");
        options.addArguments("--maximize-window");
        
        // Initialize WebDriver
        driver = new ChromeDriver(options);
        
        // Initialize WebDriverWait with 10 seconds timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Maximize browser window
        driver.manage().window().maximize();
        
        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    /**
     * Teardown method that runs after each test method.
     * Closes the WebDriver instance and cleans up resources.
     */
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
