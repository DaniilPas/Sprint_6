package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;

import static tests.TestData.BASE_URL;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get(BASE_URL);
    }

    // @BeforeEach
    // public void setUp() {
    //     FirefoxOptions options = new FirefoxOptions();
    //     options.addArguments("--headless");
    //     driver = new FirefoxDriver(options);
    //     driver.get(BASE_URL);
    // }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}