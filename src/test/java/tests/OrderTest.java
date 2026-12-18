package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.MainPage;
import pages.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest extends BaseTest {

    @ParameterizedTest
    @MethodSource("orderDataProvider")
    public void checkOrderFlow(
            String entryPoint,
            String name,
            String surname,
            String address,
            String metro,
            String phone,
            String date,
            String rentalPeriod,
            String color,
            String comment
    ) {
        MainPage mainPage = new MainPage(driver);
        mainPage.closeCookieBanner();

        if ("top".equals(entryPoint)) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillFirstStep(name, surname, address, metro, phone);
        orderPage.clickNextButton();
        orderPage.fillSecondStep(date, rentalPeriod, color, comment);
        orderPage.clickOrderButton();
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccessModalDisplayed(), "Модальное окно успешного заказа не появилось");
    }

    static Stream<Arguments> orderDataProvider() {
        return Stream.of(
                Arguments.of(
                        "top",
                        "Иван", "Иванов", "Москва, ул. Ленина, 1", "Бульвар Рокоссовского", "+79999999999",
                        "01.12.2026", "сутки", "black", "Позвоните за час"
                ),
                Arguments.of(
                        "bottom",
                        "Пётр", "Петров", "Москва, ул. Пушкина, 2", "Черкизовская", "+78888888888",
                        "02.12.2026", "двое суток", "grey", "Без звонка"
                )
        );
    }
}