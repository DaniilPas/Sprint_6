package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.MainPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru/");
        new MainPage(driver).closeCookieBanner();
    }

    @ParameterizedTest
    @MethodSource("faqData")
    public void checkFaqAnswer(int index, String expectedText) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFaqQuestion(index);
        mainPage.waitForFaqAnswerVisible(index);
        assertEquals(expectedText, mainPage.getFaqAnswerText(index));
    }

    static Stream<Arguments> faqData() {
        return Stream.of(
                Arguments.of(0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of(1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.")
        );
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}