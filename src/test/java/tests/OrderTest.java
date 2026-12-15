package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
import pages.MainPage;
import pages.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

//    @BeforeEach
//    public void setUp() {
//        FirefoxOptions options = new FirefoxOptions();
//        options.addArguments("--headless");
//        driver = new FirefoxDriver(options);
//        driver.get("https://qa-scooter.praktikum-services.ru/");
//    }

    @ParameterizedTest
    @MethodSource("entryPointProvider")
    public void checkOrderFlow(String entryPoint) {
        MainPage mainPage = new MainPage(driver);
        mainPage.closeCookieBanner();

        if ("top".equals(entryPoint)) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillFirstStep("Иван", "Иванов", "Москва, ул. Ленина, 1", "Бульвар Рокоссовского", "+79999999999");
        orderPage.clickNextButton();
        orderPage.fillSecondStep("01.12.2026", "сутки", "black", "Позвоните за час");
        orderPage.clickOrderButton();
        orderPage.confirmOrder();
        assertTrue(orderPage.isOrderSuccessModalDisplayed(), "Модальное окно успешного заказа не появилось");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    static Stream<Arguments> entryPointProvider() {
        return Stream.of(
                Arguments.of("top"),
                Arguments.of("bottom")
        );
    }
}