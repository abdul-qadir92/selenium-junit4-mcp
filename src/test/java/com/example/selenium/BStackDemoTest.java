package com.example.selenium;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.Assert.*;

/**
 * Test class for BStackDemo website functionality.
 * This class extends BaseTest to inherit WebDriver setup and teardown.
 */
public class BStackDemoTest extends BaseTest {

    private static final String BSTACK_DEMO_URL = "https://bstackdemo.com";
    private static final String EXPECTED_PAGE_TITLE = "StackDemo";

    /**
     * Test method to verify BStackDemo page loads correctly and has the correct title.
     */
    @Test
    public void testBStackDemoPageTitle() {
        // Navigate to BStackDemo website
        driver.get(BSTACK_DEMO_URL);
        
        // Wait for page to load completely
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shelf-container")));
        
        // Verify page title
        String actualPageTitle = driver.getTitle();
        assertEquals("Page title should be 'StackDemo'", EXPECTED_PAGE_TITLE, actualPageTitle);
        
        // Verify current URL
        String currentUrl = driver.getCurrentUrl();
        assertTrue("Current URL should contain 'bstackdemo.com'", currentUrl.contains("bstackdemo.com"));
    }

}
