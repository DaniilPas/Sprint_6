package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private WebDriver driver;

    // Поле «Имя»
    private By nameField = By.xpath("//input[@placeholder='* Имя']");

    // Поле «Фамилия»
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");

    // Поле «Адрес»
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле «Станция метро»
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");

    // Опция списка метро по названию станции
    private By metroOption(String stationName) {
        return By.xpath("//button[contains(@class, 'select-search__option')]//div[text()='" + stationName + "']");
    }

    // Поле «Телефон»
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка «Далее»
    private By nextButton = By.xpath("//button[text()='Далее']");

    // Поле «Когда привезти самокат»
    private By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Выпадающий список «Срок аренды»
    private By rentalPeriodDropdown = By.xpath("//div[contains(@class, 'Dropdown-control')]");

    // Опция срока аренды по тексту
    private By rentalPeriodOption(String period) {
        return By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + period + "']");
    }

    // Чекбокс «чёрный жемчуг»
    private By blackColorCheckbox = By.xpath("//input[@id='black']");

    // Чекбокс «серая безысходность»
    private By greyColorCheckbox = By.xpath("//input[@id='grey']");

    // Поле «Комментарий для курьера»
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать»
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    // Кнопка «Да» в модалке подтверждения
    private By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");

    // Заголовок модалки успешного заказа
    private By orderSuccessHeader = By.xpath("//div[contains(@class, 'Order_ModalHeader')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstStep(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(metroField).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class, 'select-search__select')]")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(metroOption(metro)));
        driver.findElement(metroOption(metro)).click();
        wait.until(ExpectedConditions.elementToBeClickable(phoneField));
        driver.findElement(phoneField).click();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void fillSecondStep(String date, String rentalPeriod, String color, String comment) {
        driver.findElement(dateField).sendKeys(date);
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();

        driver.findElement(rentalPeriodDropdown).click();
        driver.findElement(rentalPeriodOption(rentalPeriod)).click();

        if ("black".equals(color)) {
            driver.findElement(blackColorCheckbox).click();
        } else if ("grey".equals(color)) {
            driver.findElement(greyColorCheckbox).click();
        }

        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        driver.findElement(confirmOrderButton).click();
    }

    public boolean isOrderSuccessModalDisplayed() {
        return driver.findElement(orderSuccessHeader).getText().contains("Заказ оформлен");
    }
}