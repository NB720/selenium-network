import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommandsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    void commandsTest() {

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        WebElement inputField = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']"))
        );

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );

        assertTrue(inputField.isEnabled());
        assertEquals("It's enabled!", message.getText());
        System.out.println("Input field enabled and text visible");

        WebElement disableButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Disable']"))
        );

        assertEquals("Disable", disableButton.getText());
        System.out.println("Button text is changed");

        inputField.sendKeys("Bootcamp");
        inputField.clear();

        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        int yA = columnA.getLocation().getY();
        int yB = columnB.getLocation().getY();

        assertEquals(yA, yB);
        System.out.println("Columns A and B aligned successfully");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
