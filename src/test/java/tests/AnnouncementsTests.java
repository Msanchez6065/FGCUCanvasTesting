package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class AnnouncementsTests extends BaseTest {

    @Test(priority = 1)
    public void testAutoLoginForAnnouncements() throws InterruptedException {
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
    public void testOpenAnnouncements() throws InterruptedException {
        WebElement announcementsLink = driver.findElement(By.linkText("Announcements"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", announcementsLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Announcements"),
                "Announcements page did not open."
        );
    }

    @Test(priority = 4)
    public void testOpenAutomationProject() throws InterruptedException {
        WebElement automationLink = driver.findElement(
                By.xpath("//*[contains(text(),'Automation Project')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", automationLink);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", automationLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Automation Project"),
                "Automation Project page did not open."
        );
    }

    @Test(priority = 5)
    public void testDownloadGuidelinesFile() throws InterruptedException {
        String partialFileName = "CEN 4072 Final Project Presentation and report Guidelines";
        File downloadFolder = new File(DOWNLOAD_PATH);

        // Delete old matching files first so we only detect a fresh download
        File[] existingFiles = downloadFolder.listFiles();
        if (existingFiles != null) {
            for (File file : existingFiles) {
                String name = file.getName();
                if (name.contains(partialFileName) &&
                        (name.endsWith(".docx") || name.endsWith(".crdownload"))) {
                    file.delete();
                }
            }
        }

        Thread.sleep(1000);

        // Click the guidelines file link
        WebElement guidelinesLink = driver.findElement(
                By.xpath("//a[contains(text(),'CEN 4072 Final Project Presentation and report Guidelines')]")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", guidelinesLink);
        Thread.sleep(1500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", guidelinesLink);
        Thread.sleep(5000);

        // Click the top Download button in the preview page
        WebElement downloadButton = driver.findElement(
                By.xpath("//a[contains(.,'Download')] | //button[contains(.,'Download')] | //*[@title='Download']")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", downloadButton);

        // Wait up to 25 seconds for the file to appear
        boolean fileFound = false;
        for (int i = 0; i < 25; i++) {
            File[] files = downloadFolder.listFiles();
            if (files != null) {
                for (File file : files) {
                    String name = file.getName();
                    if (name.contains(partialFileName)
                            && name.endsWith(".docx")
                            && !name.endsWith(".crdownload")) {
                        fileFound = true;
                        break;
                    }
                }
            }

            if (fileFound) {
                break;
            }

            Thread.sleep(1000);
        }

        Assert.assertTrue(fileFound, "Guidelines file was not downloaded.");
    }

    @Test(priority = 6)
    public void testAnnouncementDetailsStillInCourse() {
        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("announcements")
                        || driver.getPageSource().contains("Automation Project"),
                "Announcement details page did not stay within Announcements."
        );
    }
}