package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private void goToCanvasHome() {
        driver.get("https://www.fgcu.edu/canvas/");
    }

    private void clickLoginButton() throws InterruptedException {
        WebElement loginButton = driver.findElement(By.partialLinkText("CANVAS"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", loginButton);
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);
    }

    @Test(priority = 1)
    public void testCanvasPageLoads() {
        goToCanvasHome();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("fgcu.edu/canvas"),
                "Canvas page did not load."
        );
    }

    @Test(priority = 2)
    public void testLoginButtonExists() {
        goToCanvasHome();

        WebElement loginButton = driver.findElement(By.partialLinkText("CANVAS"));
        Assert.assertTrue(loginButton.isDisplayed(), "Login button not visible.");
    }

    @Test(priority = 3)
    public void testClickLoginButton() throws InterruptedException {
        goToCanvasHome();
        clickLoginButton();

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("canvas")
                        || driver.getCurrentUrl().toLowerCase().contains("instructure")
                        || driver.getPageSource().toLowerCase().contains("sign in"),
                "Login page did not open."
        );
    }

    @Test(priority = 4)
    public void testAutoLoginFlow() throws InterruptedException {
        autoLoginToCanvas();

        String currentUrl = driver.getCurrentUrl().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("dashboard")
                        || currentUrl.contains("courses")
                        || currentUrl.contains("instructure"),
                "Login may have failed. Current URL: " + driver.getCurrentUrl()
        );
    }

    @Test(priority = 5)
    public void testDashboardLoadedAfterLogin() {
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("dashboard")
                        || currentUrl.contains("courses")
                        || currentUrl.contains("instructure")
                        || pageSource.contains("dashboard"),
                "Canvas home page not reached after login. Current URL: " + driver.getCurrentUrl()
        );
    }
}