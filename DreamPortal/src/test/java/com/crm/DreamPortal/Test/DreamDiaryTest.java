package com.crm.DreamPortal.Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.Base.BaseClass;
import com.crm.dreamportal.Pages.HomePage;

public class DreamDiaryTest extends BaseClass {

    @Test
    public void validateDreamDiaryTable() {
        HomePage page = new HomePage(driver);
        page.waitForLoaderToAppearAndDisappear();
        page.clickMyDreams();

        // Switch to dreams-diary.html tab using wait instead of sleep
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(driver1 -> {
            for (String handle : driver1.getWindowHandles()) {
                driver1.switchTo().window(handle);
                if (driver1.getCurrentUrl().contains("dreams-diary.html")) {
                    return true;
                }
            }
            return false;
        });

        // Wait for table to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table/tbody/tr")));

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        Assert.assertEquals(rows.size(), 10, "❌ Expected 10 rows in dream diary table");

        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            Assert.assertEquals(cols.size(), 3, "❌ Each row must have 3 columns");

            String dreamName = cols.get(0).getText().trim();
            String daysAgo = cols.get(1).getText().trim();
            String dreamType = cols.get(2).getText().trim();

            Assert.assertFalse(dreamName.isEmpty(), "❌ Dream name should not be empty");
            Assert.assertFalse(daysAgo.isEmpty(), "❌ Days Ago should not be empty");
            Assert.assertTrue(dreamType.equalsIgnoreCase("Good") || dreamType.equalsIgnoreCase("Bad"),
                    "❌ Invalid Dream Type: " + dreamType);

            System.out.printf("✅ [%s] - %s days ago - Type: %s%n", dreamName, daysAgo, dreamType);
        }

        System.out.println("✅ All dream diary entries validated successfully.");
    }
}