import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Opens Chrome before each test and closes it afterwards, even when the test fails.
 *
 * Selenium Manager finds a matching ChromeDriver by itself, so no driver path is needed.
 * Run with -Dheadless=true to keep the browser window hidden, for example in CI.
 */
abstract class BrowserTest {

    static final String BASE_URL = "https://the-internet.herokuapp.com";

    protected WebDriver driver;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
