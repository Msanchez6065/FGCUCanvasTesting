package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    // Put your credentials here locally only
    protected static final String FGCU_USERNAME = "Enter username here";
    protected static final String FGCU_PASSWORD = "enter password here";

    // Download folder for file download tests
    protected static final String DOWNLOAD_PATH = "Download Path";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", DOWNLOAD_PATH);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("safebrowsing.enabled", true);

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.fgcu.edu/canvas/");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void goToCanvasLoginPage() throws InterruptedException {
        driver.get("https://www.fgcu.edu/canvas/");

        WebElement loginButton = driver.findElement(By.partialLinkText("CANVAS"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", loginButton);
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);
    }

    protected void autoLoginToCanvas() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        goToCanvasLoginPage();
        Thread.sleep(2000);

        try {
            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[type='email'], input[name='loginfmt'], input[id='i0116']")
                    )
            );
            emailField.clear();
            emailField.sendKeys(FGCU_USERNAME);
            System.out.println("Email entered.");
        } catch (Exception e) {
            System.out.println("Email field not found: " + e.getMessage());
        }

        try {
            WebElement nextButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[type='submit'], button[type='submit'], #idSIButton9")
                    )
            );
            nextButton.click();
            System.out.println("Next clicked.");
        } catch (Exception e) {
            System.out.println("Next button not found: " + e.getMessage());
        }

        Thread.sleep(1000);

        try {
            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[type='password'], input[name='passwd'], input[id='i0118']")
                    )
            );
            passwordField.clear();
            passwordField.sendKeys(FGCU_PASSWORD);
            System.out.println("Password entered.");
        } catch (Exception e) {
            System.out.println("Password field not found: " + e.getMessage());
        }

        try {
            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[type='submit'], button[type='submit'], #idSIButton9")
                    )
            );
            signInButton.click();
            System.out.println("Sign in clicked.");
        } catch (Exception e) {
            System.out.println("Sign in button not found: " + e.getMessage());
        }

        Thread.sleep(1000);

        try {
            WebElement staySignedIn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("#idSIButton9, button[value='yes']")
                    )
            );
            staySignedIn.click();
            System.out.println("Stay signed in handled.");
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Stay signed in prompt did not appear.");
        }

        try {
            WebElement duoDeviceButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(.,'Yes, this is my device')]")
                    )
            );
            duoDeviceButton.click();
            System.out.println("Duo device confirmation clicked.");
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Duo prompt did not appear.");
        }

        Thread.sleep(1000);
    }
}