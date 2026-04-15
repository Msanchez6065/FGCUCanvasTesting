package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AccountTests extends BaseTest {

    @BeforeClass
    public void setUpAndLogin() throws InterruptedException {
        autoLoginToCanvas();
    }

    @Test(priority = 1)
    public void testOpenAccountMenu() throws InterruptedException {
        WebElement account = driver.findElement(By.xpath("//a[contains(.,'Account')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", account);
        Thread.sleep(1000);

        Assert.assertTrue(
                driver.getPageSource().contains("Notifications"),
                "Account menu did not open."
        );
    }

    @Test(priority = 2)
    public void testClickNotifications() throws InterruptedException {
        WebElement notifications = driver.findElement(By.linkText("Notifications"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", notifications);
        Thread.sleep(1500);

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("notifications")
                        || driver.getPageSource().contains("Notifications"),
                "Notifications page did not open."
        );
    }

    @Test(priority = 3)
    public void testClickProfile() throws InterruptedException {
        WebElement profile = driver.findElement(By.linkText("Profile"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", profile);
        Thread.sleep(1500);

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("profile")
                        || driver.getPageSource().contains("User Profile")
                        || driver.getPageSource().contains("Marco Sanchez"),
                "Profile page did not open."
        );
    }

    @Test(priority = 4)
    public void testClickSettings() throws InterruptedException {
        WebElement settings = driver.findElement(By.linkText("Settings"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", settings);
        Thread.sleep(1500);

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("settings")
                        || driver.getPageSource().contains("Settings"),
                "Settings page did not open."
        );
    }

    @Test(priority = 5)
    public void testEditBiography() throws InterruptedException {

        WebElement profile = driver.findElement(By.linkText("Profile"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", profile);
        Thread.sleep(1500);

        Assert.assertTrue(
                driver.getPageSource().contains("User Profile")
                        || driver.getPageSource().contains("Marco Sanchez"),
                "Profile page did not reopen."
        );

        WebElement editProfileButton = driver.findElement(
                By.xpath("//a[normalize-space()='Edit Profile'] | //button[normalize-space()='Edit Profile']")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editProfileButton);
        Thread.sleep(1500);

        Assert.assertTrue(
                driver.getPageSource().contains("Biography")
                        || driver.getPageSource().contains("Edit Profile"),
                "Edit Profile page did not open."
        );

        String bioText = "FGCU student studying software testing and cybersecurity.";

        WebElement biographyField = driver.findElement(
                By.xpath("//textarea[contains(@name,'bio') or contains(@id,'bio') or contains(@aria-label,'Biography')] | //textarea")
        );
        biographyField.clear();
        biographyField.sendKeys(bioText);
        Thread.sleep(1000);

        WebElement saveProfileButton = driver.findElement(
                By.xpath("//button[contains(.,'Save Profile')] | //input[@value='Save Profile']")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveProfileButton);
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveProfileButton);
        Thread.sleep(2000);

        Assert.assertTrue(
                driver.getPageSource().contains("FGCU student studying software testing and cybersecurity."),
                "Biography was not updated successfully."
        );
    }
}
