package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class ModulesTests extends BaseTest {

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
    public void testOpenModules() throws InterruptedException {
        WebElement modulesLink = driver.findElement(By.linkText("Modules"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", modulesLink);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Modules"),
                "Modules page did not open."
        );
    }

    @Test(priority = 4)
    public void testOpenWhiteBoxTesting() throws InterruptedException {
        WebElement whiteBoxLink = driver.findElement(
                By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'white box testing')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", whiteBoxLink);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", whiteBoxLink);
        Thread.sleep(5000);

        Assert.assertTrue(
                driver.getPageSource().toLowerCase().contains("white box"),
                "White box testing file did not open."
        );
    }

    @Test(priority = 5)
    public void testDownloadWhiteBoxPowerPoint() throws InterruptedException {
        String partialFileName = "white box";
        File downloadFolder = new File(DOWNLOAD_PATH);

        // Delete old matching files first
        File[] existingFiles = downloadFolder.listFiles();
        if (existingFiles != null) {
            for (File file : existingFiles) {
                String name = file.getName().toLowerCase();
                if (name.contains(partialFileName)
                        && (name.endsWith(".pptx") || name.endsWith(".crdownload"))) {
                    file.delete();
                }
            }
        }

        Thread.sleep(1000);

        // Click top Download button in preview page
        WebElement downloadButton = driver.findElement(
                By.xpath("//a[contains(.,'Download')] | //button[contains(.,'Download')] | //*[@title='Download']")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", downloadButton);

        // Wait up to 25 seconds for the pptx file to appear
        boolean fileFound = false;
        for (int i = 0; i < 25; i++) {
            File[] files = downloadFolder.listFiles();
            if (files != null) {
                for (File file : files) {
                    String name = file.getName().toLowerCase();
                    if (name.contains(partialFileName)
                            && name.endsWith(".pptx")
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

        Assert.assertTrue(fileFound, "White Box PowerPoint was not downloaded.");
    }

    @Test(priority = 6)
    public void testReturnToModulesPage() throws InterruptedException {
        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Modules"),
                "Did not return to Modules page."
        );
    }
}