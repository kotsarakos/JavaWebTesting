import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckboxTest extends BrowserTest {

    @Test
    void testCheckboxes() {
        driver.get(BASE_URL + "/checkboxes");

        // Spot the checkboxes
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        assertEquals(2, checkboxes.size(), "The page should have two checkboxes");

        // Tick every checkbox that isn't ticked yet
        for (WebElement checkbox : checkboxes) {
            if (!checkbox.isSelected()) checkbox.click();
        }

        assertTrue(checkboxes.get(0).isSelected(), "Checkbox 1 is not checked");
        assertTrue(checkboxes.get(1).isSelected(), "Checkbox 2 is not checked");
    }
}
