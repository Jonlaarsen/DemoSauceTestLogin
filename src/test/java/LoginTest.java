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

    // VG TEST 1
    @Test
    void wrongUsernameTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("wrong_user");

        logger.info("entered username: wrong_user");


        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        logger.info("entered password: wrong_password ");


        driver.findElement(By.id("login-button"))
                .click();

        logger.info("pressed: login button");


        String errorMessage =
                driver.findElement(By.cssSelector("h3[data-test='error']"))
                        .getText();

        assertTrue(errorMessage.contains("Username and password do not match"));
        logger.info( errorMessage);
        logger.info("Invalid username test failed successfully: Error message shown");

    }

    // VG TEST 2
    @Test
    void wrongPasswordTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        logger.info("entered username: standard_user");


        driver.findElement(By.id("password"))
                .sendKeys("wrong_password");

        logger.info("entered password: wrong_password ");


        driver.findElement(By.id("login-button"))
                .click();

        logger.info("pressed: login button");


        String errorMessage =
                driver.findElement(By.cssSelector("h3[data-test='error']"))
                        .getText();

        assertTrue(errorMessage.contains("Username and password do not match"));
        logger.info( errorMessage);
        logger.info("Invalid password test failed successfully: Error message shown ");

    }

}