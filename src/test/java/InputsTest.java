import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InputsTest extends BrowserTest {

    @Test
    void testArrowKeysIncreaseValue() {
        driver.get(BASE_URL + "/inputs");

        WebElement input = driver.findElement(By.tagName("input"));

        // Each arrow-up press raises the number by one
        input.sendKeys(Keys.ARROW_UP);
        input.sendKeys(Keys.ARROW_UP);

        // Wait until the value has updated, at most 5 seconds, instead of a fixed pause
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.attributeToBe(input, "value", "2"));

        assertEquals("2", input.getAttribute("value"));
    }
}
