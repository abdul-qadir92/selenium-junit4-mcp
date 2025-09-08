package com.example.selenium;

import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.Assert.*;

/**
 * Selenium test class using JUnit 4 without Page Factory model.
 * This class demonstrates basic Selenium WebDriver operations and extends BaseTest for driver management.
 * 
 * NOTE: This class is currently disabled using @Ignore annotation.
 */
@Ignore("SeleniumTest class is disabled")
public class SeleniumTest extends BaseTest {

    /**
     * Test method to verify basic navigation and page title.
     */
    @Test
    public void testBasicNavigation() {
        // Navigate to Google
        driver.get("https://www.google.com");
        
        // Verify page title
        String pageTitle = driver.getTitle();
        assertTrue("Page title should contain 'Google'", pageTitle.contains("Google"));
        
        // Verify current URL
        String currentUrl = driver.getCurrentUrl();
        assertTrue("Current URL should contain 'google.com'", currentUrl.contains("google.com"));
    }

    /**
     * Test method to verify search functionality on Google.
     */
    @Test
    public void testGoogleSearch() {
        // Navigate to Google
        driver.get("https://www.google.com");
        
        // Find search box and enter search term
        WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("q")));
        searchBox.clear();
        searchBox.sendKeys("Selenium WebDriver");
        
        // Submit search
        searchBox.submit();
        
        // Wait for page to load and verify we're on search results page
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        
        // Verify we're on a Google search results page
        String currentUrl = driver.getCurrentUrl();
        assertTrue("Current URL should contain 'google.com/search'", currentUrl.contains("google.com/search"));
        
        // Verify page title is not empty
        String pageTitle = driver.getTitle();
        assertTrue("Page title should not be empty", !pageTitle.isEmpty());
    }

    /**
     * Test method to verify element interactions.
     */
    @Test
    public void testElementInteractions() {
        // Navigate to a test page (using httpbin.org for testing)
        driver.get("https://httpbin.org/forms/post");
        
        // Find and interact with form elements
        WebElement customerName = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("custname")));
        customerName.clear();
        customerName.sendKeys("John Doe");
        
        WebElement email = driver.findElement(By.name("custemail"));
        email.clear();
        email.sendKeys("john.doe@example.com");
        
        WebElement telephone = driver.findElement(By.name("custtel"));
        telephone.clear();
        telephone.sendKeys("123-456-7890");
        
        // Verify the values were entered correctly
        assertEquals("John Doe", customerName.getAttribute("value"));
        assertEquals("john.doe@example.com", email.getAttribute("value"));
        assertEquals("123-456-7890", telephone.getAttribute("value"));
    }

    /**
     * Test method to verify page source and element presence.
     */
    @Test
    public void testPageSourceAndElements() {
        // Navigate to a simple HTML page
        driver.get("https://httpbin.org/html");
        
        // Verify page source contains expected content
        String pageSource = driver.getPageSource();
        assertTrue("Page source should contain 'Herman Melville'", pageSource.contains("Herman Melville"));
        
        // Find and verify specific elements
        WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));
        assertTrue("Heading should be displayed", heading.isDisplayed());
        
        // Find all paragraphs
        java.util.List<WebElement> paragraphs = driver.findElements(By.tagName("p"));
        assertTrue("Should have at least one paragraph", paragraphs.size() > 0);
    }

    /**
     * Test method to demonstrate exception handling and assertions.
     */
    @Test
    public void testExceptionHandling() {
        // Navigate to a page
        driver.get("https://www.google.com");
        
        // Test that an element that doesn't exist throws NoSuchElementException
        try {
            driver.findElement(By.id("non-existent-element"));
            fail("Should have thrown NoSuchElementException");
        } catch (org.openqa.selenium.NoSuchElementException e) {
            // Expected exception
            assertTrue("Exception message should contain 'no such element'", 
                      e.getMessage().contains("no such element"));
        }
    }
}
