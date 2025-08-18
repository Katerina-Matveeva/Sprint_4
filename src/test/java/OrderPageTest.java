import org.hamcrest.MatcherAssert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.hamcrest.core.StringContains.containsString;


@RunWith(Parameterized.class)
public class OrderPageTest extends BaseTest {


    final String name;
    final String surname;
    final String address;
    final String subwayStation;
    final String phone;
    final String date;
    final String rentDuration;
    final String expectedOrderSuccessText = "Заказ оформлен";

    public OrderPageTest(String name, String surname, String address, String subwayStation, String phone, String date, String rentDuration) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.subwayStation = subwayStation;
        this.phone = phone;
        this.date = date;
        this.rentDuration = rentDuration;
    }

    @Parameterized.Parameters
    public static Object[][] getTextData() {
        return new Object[][]{
                {"Екатерина", "Мурка", "Казанская 138", "Бульвар Рокоссовского", "+79532237450", "16.08.2025", "сутки"},
                {"Клава", "Петровна", "Тимирязево 15", "Тимирязевская", "89532237450", "18.08.2025", "семеро суток"},

        };
    }

    @Test
    public void placeOrderHeaderButton() {
        OrderPage orderPage = this.orderPage; // Использую уже созданный экземпляр в BaseTest
        orderPage.openPage();

        orderPage.clickOrderButtonHeader();
        orderPage.waitForLoad(orderPage.nameField);
        orderPage.fillFirstPage(name, surname, address, subwayStation, phone);
        orderPage.clickNextButtonForm();
        orderPage.waitForLoad(orderPage.rentDropdown);
        orderPage.fillSecondPage(date, rentDuration);
        orderPage.clickOrderButtonForm();
        orderPage.waitForLoad(orderPage.confirmButtonForm);
        orderPage.clickConfirmButtonForm();

        // Ожидаем появления сообщения об успешном заказе
        orderPage.waitForLoad(orderPage.orderSuccessMessage);

        MatcherAssert.assertThat(
                "Problem with creating a new order",
               orderPage.getOrderSuccessMessage(),
                containsString(this.expectedOrderSuccessText)
       );
    }

    @Test
    public void placeOrderHowToButton() {

        OrderPage orderPage = this.orderPage; // Использую уже созданный экземпляр в BaseTest
        orderPage.openPage();

        orderPage.scrollToButtonHowTo();
        orderPage.waitForLoad(orderPage.orderButtonHowTo);
        orderPage.clickOrderButtonHowTo();
        orderPage.waitForLoad(orderPage.nameField);
        orderPage.fillFirstPage(name, surname, address, subwayStation, phone);
        orderPage.clickNextButtonForm();
        orderPage.waitForLoad(orderPage.rentDropdown);
        orderPage.fillSecondPage(date, rentDuration);
        orderPage.clickOrderButtonForm();
        orderPage.waitForLoad(orderPage.confirmButtonForm);
        orderPage.clickConfirmButtonForm();

        // Ожидаем появления сообщения об успешном заказе
        orderPage.waitForLoad(orderPage.orderSuccessMessage);

        MatcherAssert.assertThat(
                "Problem with creating a new order",
                orderPage.getOrderSuccessMessage(),
                containsString(this.expectedOrderSuccessText)
        );

    }
}