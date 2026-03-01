package com.crm.DreamPortal.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.Base.BaseClass;
import com.crm.dreamportal.Pages.HomePage;

public class CoreUITest extends BaseClass {

    @Test(priority = 1)
    public void testLoaderDisappears() {
        HomePage home = new HomePage(driver);
        long duration = home.waitForLoaderToAppearAndDisappear();
        System.out.println("Loader duration: " + duration + "ms");

        Assert.assertTrue(duration >= 2000 && duration <= 5000,
                "Loader duration not in expected range (2-5s)");
        Reporter.log("Over spinner.. " + true);
    }

    @Test(priority = 2)
    public void testMainContentAndButtonVisible() {
        HomePage home = new HomePage(driver, wait);

        Assert.assertTrue(home.isMainContentVisible(), "Main content is not visible.");
        Assert.assertTrue(home.isMyDreamsButtonVisible(), "'My Dreams' button is not visible.");
    }

    @Test(priority = 3)
    public void testMyDreamsOpens() {
        HomePage home = new HomePage(driver, wait);

        String originalWindow = driver.getWindowHandle();
        int initialTabCount = driver.getWindowHandles().size();

        home.clickMyDreams();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getWindowHandles().size() == initialTabCount + 2);

        List<String> windows = new ArrayList<>(driver.getWindowHandles());
        Assert.assertEquals(windows.size(), initialTabCount + 2, "Two new tabs were not opened.");

        boolean diaryFound = false;
        boolean totalFound = false;

        for (String handle : windows) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                String currentUrl = driver.getCurrentUrl();
                System.out.println("Opened URL: " + currentUrl);

                if (currentUrl.contains("dreams-diary.html")) diaryFound = true;
                if (currentUrl.contains("dreams-total.html")) totalFound = true;
            }
        }

        Assert.assertTrue(diaryFound, "'dreams-diary.html' was not opened.");
        Assert.assertTrue(totalFound, "'dreams-total.html' was not opened.");
        driver.switchTo().window(originalWindow);
    }
}