package com.crm.dreamportal.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By loader = By.className("spinner");
    private final By mainContent = By.className("main-container");
    private final By myDreamsBtn = By.id("dreamButton");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Waits for loader to appear and disappear
    public long waitForLoaderToAppearAndDisappear() {
        long start = System.currentTimeMillis();
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(loader));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (TimeoutException e) {
            System.out.println("⚠️ Loader still loading or took too long.");
        }
        long end = System.currentTimeMillis();
        return end - start;
    }

    // Verifies if main content is visible
    public boolean isMainContentVisible() {
        return driver.findElement(mainContent).isDisplayed();
    }

    // Verifies if "My Dreams" button is visible
    public boolean isMyDreamsButtonVisible() {
        return driver.findElement(myDreamsBtn).isDisplayed();
    }

    // Clicks the "My Dreams" button
    public void clickMyDreams() {
        if (isMyDreamsButtonVisible())
            driver.findElement(myDreamsBtn).click();
        else
            System.out.println("⚠️ 'My Dreams' button not found.");
    }

    // Gets the href value of the "My Dreams" button
    public String getMyDreamsHref() {
        WebElement btn = driver.findElement(myDreamsBtn);
        return btn.getAttribute("href");
    }

    // Checks if loader is completely gone
    public boolean isLoaderGone() {
        return driver.findElements(loader).isEmpty();
    }
}