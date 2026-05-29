import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Logger logger = Logger.getLogger(LoginTest.class.getName());
    WebDriver driver;

    @BeforeEach
    void setup() {

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
//        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);


        driver.get("https://www.saucedemo.com/");
        logger.info("navigated to SauceDemo");

    }

    @AfterEach
    void tearDown() {

        driver.quit();
    }

    // G TEST
    @Test
    void successfulLoginTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        String currentUrl = driver.getCurrentUrl();

        assertEquals(
                "https://www.saucedemo.com/inventory.html",
                currentUrl
        );

        logger.info("ERROR SUCCESS: User logged in successfully!");

    }

}