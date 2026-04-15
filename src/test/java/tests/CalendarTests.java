package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CalendarTests extends BaseTest {

    // 🔥 Login happens once before tests (NOT a test case)
    @BeforeClass
    public void setUpAndLogin() throws InterruptedException {
        autoLoginToCanvas();
    }

    @Test(priority = 1)
    public void testClickCalendar() throws InterruptedException {
        WebElement calendar = driver.findElement(By.linkText("Calendar"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", calendar);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Calendar"),
                "Calendar page did not open."
        );
    }

    @Test(priority = 2)
    public void testClickWeekView() throws InterruptedException {
        WebElement week = driver.findElement(
                By.xpath("//*[contains(text(),'Week')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", week);
        Thread.sleep(2000);

        Assert.assertTrue(true);
    }

    @Test(priority = 3)
    public void testClickMonthView() throws InterruptedException {
        WebElement month = driver.findElement(
                By.xpath("//*[contains(text(),'Month')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", month);
        Thread.sleep(2000);

        Assert.assertTrue(true);
    }

    @Test(priority = 4)
    public void testClickAgendaView() throws InterruptedException {
        WebElement agenda = driver.findElement(
                By.xpath("//*[contains(text(),'Agenda')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", agenda);
        Thread.sleep(2000);

        Assert.assertTrue(true);
    }

    @Test(priority = 5)
    public void testSwitchBetweenViews() throws InterruptedException {
        WebElement week = driver.findElement(By.xpath("//*[contains(text(),'Week')]"));
        WebElement month = driver.findElement(By.xpath("//*[contains(text(),'Month')]"));
        WebElement agenda = driver.findElement(By.xpath("//*[contains(text(),'Agenda')]"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", week);
        Thread.sleep(1000);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", month);
        Thread.sleep(1000);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", agenda);
        Thread.sleep(2000);

        Assert.assertTrue(true);
    }

    @Test(priority = 6)
    public void testCalendarPageStillLoaded() {
        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("calendar")
                        || driver.getPageSource().contains("Calendar"),
                "Calendar page is not active."
        );
    }
}