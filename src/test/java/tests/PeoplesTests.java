package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PeoplesTests extends BaseTest {

    @Test(priority = 1)
    public void testAutoLogin() throws InterruptedException {
        autoLoginToCanvas();

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("dashboard")
                        || driver.getCurrentUrl().toLowerCase().contains("courses")
                        || driver.getCurrentUrl().toLowerCase().contains("instructure"),
                "Login may have failed."
        );
    }

    @Test(priority = 2)
    public void testOpenCourse() throws InterruptedException {
        WebElement courseLink = driver.findElement(
                By.xpath("//a[contains(.,'CEN 4072')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", courseLink);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", courseLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Software Testing")
                        || driver.getPageSource().contains("CEN 4072"),
                "Course page did not open."
        );
    }

    @Test(priority = 3)
    public void testOpenPeople() throws InterruptedException {
        WebElement peopleLink = driver.findElement(By.linkText("People"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", peopleLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("People"),
                "People page did not open."
        );
    }

    @Test(priority = 4)
    public void testClickInstructor() throws InterruptedException {
        WebElement instructor = driver.findElement(
                By.xpath("//*[contains(text(),'Deepa Devasenapathy')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", instructor);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", instructor);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Deepa")
                        || driver.getPageSource().contains("Devasenapathy"),
                "Instructor page did not open."
        );
    }

    @Test(priority = 5)
    public void testGoBack() throws InterruptedException {
        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("People"),
                "Did not return to People page."
        );
    }
    @Test(priority = 6)
    public void testInstructorProfileLoaded() throws InterruptedException {
        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("users")
                        || driver.getPageSource().contains("Deepa")
                        || driver.getPageSource().contains("Devasenapathy"),
                "Instructor profile may not have loaded correctly."
        );
    }
}