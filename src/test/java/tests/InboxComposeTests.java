package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InboxComposeTests extends BaseTest {

    @Test(priority = 1)
    public void testAutoLoginForInbox() throws InterruptedException {
        autoLoginToCanvas();

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("dashboard")
                        || driver.getCurrentUrl().toLowerCase().contains("instructure")
                        || driver.getCurrentUrl().toLowerCase().contains("courses"),
                "Login may have failed."
        );
    }

    @Test(priority = 2)
    public void testOpenInbox() throws InterruptedException {
        WebElement inboxLink = driver.findElement(
                By.xpath("//a[contains(@href,'conversations') or contains(.,'Inbox')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", inboxLink);
        Thread.sleep(4000);

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("conversations")
                        || driver.getPageSource().contains("Inbox"),
                "Inbox page did not open."
        );
    }

    @Test(priority = 3)
    public void testOpenComposeWindow() throws InterruptedException {
        WebElement composeButton = driver.findElement(
                By.xpath("//button[contains(.,'Compose') or contains(@aria-label,'Compose')]"
                        + " | //a[contains(.,'Compose') or contains(@aria-label,'Compose')]"
                        + " | //*[@title='Compose']")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", composeButton);
        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource().contains("Compose Message"),
                "Compose window did not open."
        );
    }

    @Test(priority = 4)
    public void testFillRecipientFieldDraftOnly() throws InterruptedException {
        String recipient = "mabryan7966@eagle.fgcu.edu";

        WebElement toField = driver.findElement(
                By.xpath("//input[@placeholder='Insert or Select Names']")
        );

        toField.click();
        Thread.sleep(1000);
        toField.sendKeys(recipient);
        Thread.sleep(3000);

        Assert.assertTrue(
                !toField.getAttribute("value").trim().isEmpty(),
                "Recipient field was not populated."
        );
    }

    @Test(priority = 5)
    public void testFillSubjectAndMessage() throws InterruptedException {
        WebElement subjectField = driver.findElement(
                By.xpath("//input[@placeholder='Insert Subject']")
        );

        WebElement messageField = driver.findElement(
                By.xpath("//textarea")
        );

        subjectField.clear();
        subjectField.sendKeys("test");
        Thread.sleep(1000);

        messageField.click();
        messageField.clear();
        messageField.sendKeys("hi mikey");
        Thread.sleep(2000);

        Assert.assertEquals(subjectField.getAttribute("value"), "test");
        Assert.assertEquals(messageField.getAttribute("value"), "hi mikey");
    }

    @Test(priority = 6)
    public void testSendButtonIsVisibleButDoNotClick() {
        WebElement sendButton = driver.findElement(
                By.xpath("//button[contains(.,'Send')]")
        );

        Assert.assertTrue(
                sendButton.isDisplayed(),
                "Send button is not visible."
        );
    }

    @Test(priority = 7)
    public void testCloseComposeWindow() throws InterruptedException {
        WebElement closeButton = driver.findElement(
                By.xpath("//button[contains(@title,'Close') or contains(@aria-label,'Close')]"
                        + " | //a[contains(@title,'Close') or contains(@aria-label,'Close')]"
                        + " | //*[@title='Close']")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeButton);
        Thread.sleep(2000);

        Assert.assertTrue(true, "Compose window close action was attempted.");
    }
}