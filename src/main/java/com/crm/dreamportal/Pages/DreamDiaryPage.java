package com.crm.dreamportal.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DreamDiaryPage {

    private WebDriver driver;

    // Locator for all rows in the tbody
    private By allRows = By.xpath("//table/tbody/tr");

    public DreamDiaryPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getAllRows() {
        return driver.findElements(allRows);
    }

    public boolean isValidDreamType(String type) {
        return type.equalsIgnoreCase("Good") || type.equalsIgnoreCase("Bad");
    }

    public boolean isRowComplete(WebElement row) {
        List<WebElement> columns = row.findElements(By.tagName("td"));
        if (columns.size() < 3) return false;
        return !columns.get(0).getText().trim().isEmpty() &&
               !columns.get(1).getText().trim().isEmpty() &&
               !columns.get(2).getText().trim().isEmpty();
    }
}