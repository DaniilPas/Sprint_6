package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private WebDriver driver;

    // Верхняя кнопка «Заказать» в шапке страницы
    private By topOrderButton = By.xpath("//div[contains(@class, 'Header_Nav')]//button[text()='Заказать']");

    // Нижняя кнопка «Заказать» в блоке «Как это работает»
    private By bottomOrderButton = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Вопросы в разделе «Вопросы о важном»
    private By faqQuestion(int index) {
        return By.xpath("//div[@id='accordion__heading-" + index + "']");
    }

    // Ответы в разделе «Вопросы о важном»
    private By faqAnswer(int index) {
        return By.xpath("//div[@id='accordion__panel-" + index + "']");
    }

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void closeCookieBanner() {
        List<WebElement> banners = driver.findElements(By.xpath("//div[contains(@class, 'App_CookieConsent')]"));
        if (!banners.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].remove();", banners.get(0));
        }
    }

    public void clickFaqQuestion(int index) {
        driver.findElement(faqQuestion(index)).click();
    }

    public void waitForFaqAnswerVisible(int index) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(faqAnswer(index)));
    }

    public String getFaqAnswerText(int index) {
        return driver.findElement(faqAnswer(index)).getText();
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        driver.findElement(bottomOrderButton).click();
    }
}