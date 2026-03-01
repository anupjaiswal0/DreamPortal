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

public class DreamSummaryTest extends BaseClass {

    @Test
    public void validateDreamSummaryTable() {
        HomePage home = new HomePage(driver);
        home.waitForLoaderToAppearAndDisappear();
        home.clickMyDreams();

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(driver1 -> {
            for (String handle : driver1.getWindowHandles()) {
                driver1.switchTo().window(handle);
                if (driver1.getCurrentUrl().contains("dreams-total.html")) {
                    return true;
                }
            }
            return false;
        });

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table/tbody/tr")));

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        Assert.assertEquals(rows.size(), 5, "Expected 5 rows in summary table");

        int good = Integer.parseInt(rows.get(0).findElement(By.xpath("td[2]")).getText().trim());
        int bad = Integer.parseInt(rows.get(1).findElement(By.xpath("td[2]")).getText().trim());
        int total = Integer.parseInt(rows.get(2).findElement(By.xpath("td[2]")).getText().trim());
        int recurringCount = Integer.parseInt(rows.get(4).findElement(By.xpath("td[2]")).getText().trim());

        Assert.assertEquals(good, 6, "Good Dreams count mismatch");
        Assert.assertEquals(bad, 4, "Bad Dreams count mismatch");
        Assert.assertEquals(total, 10, "Total Dreams count mismatch");
        Assert.assertEquals(recurringCount, 2, "Recurring Dreams count mismatch");

        System.out.println("Dream summary stats validated successfully.");
    }
}