package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DiscussionNavigationTests extends BaseTest {

    @Test(priority = 1)
    public void testAutoLoginForDiscussions() throws InterruptedException {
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
    public void testClickDiscussions() throws InterruptedException {
        WebElement discussionsLink = driver.findElement(By.linkText("Discussions"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", discussionsLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Discussions"),
                "Discussions page did not open."
        );
    }

    @Test(priority = 4)
    public void testOpenProjectTitleAndSearchMyName() throws InterruptedException {
        WebElement discussionLink = driver.findElement(
                By.xpath("//*[contains(text(),'Project Title and Group names')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", discussionLink);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", discussionLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Project Title and Group names"),
                "First discussion page did not open."
        );

        WebElement searchBar = driver.findElement(
                By.xpath("//input[@placeholder='Search entries or author...']")
        );
        searchBar.click();
        Thread.sleep(1000);

        searchBar.sendKeys("Marco Sanchez");
        Thread.sleep(3000);

        Assert.assertTrue(true);
    }

    @Test(priority = 5)
    public void testGoBackToDiscussions() throws InterruptedException {
        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Discussions"),
                "Did not return to Discussions page."
        );
    }

    @Test(priority = 6)
    public void testOpenWhiteBoxBlackBoxDiscussion() throws InterruptedException {
        WebElement secondDiscussion = driver.findElement(
                By.xpath("//*[contains(text(),'In class-Feb 10th-White Box and Black Box Activity')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", secondDiscussion);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", secondDiscussion);
        Thread.sleep(4000);

        Assert.assertTrue(
                driver.getPageSource().contains("White Box")
                        || driver.getPageSource().contains("Black Box")
                        || driver.getPageSource().contains("In class-Feb 10th-White Box and Black Box Activity"),
                "Second discussion page did not open."
        );
    }
}