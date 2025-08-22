import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebElement;

import java.util.List;


@RunWith(Parameterized.class)
public class MainPageAccordionTest extends BaseTest {

    final int faqItemIndex;
    final String expectedText;

    public MainPageAccordionTest(int faqItemIndex, String expectedText) {
        this.faqItemIndex = faqItemIndex;
        this.expectedText = expectedText;
    }

    public static final String ANSWER_PRICE = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
    public static final String ANSWER_MULTIPLE_SCOOTERS = "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
    public static final String ANSWER_RENTAL_TIME = "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
    public static final String ANSWER_SCOOTER_FOR_TODAY = "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
    public static final String EXTEND_THE_RENT = "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.";
    public static final String ABOUT_THE_CHARGER = "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
    public static final String ABOUT_CANCELING_AN_ORDER = "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.";
    public static final String BEYOND_THE_MKAD = "Да, обязательно. Всем самокатов! И Москве, и Московской области.";


    @Parameterized.Parameters(name = "Тест для элемента {0}: ожидаемый текст - {0}")
    public static Object[][] getTextData() {
        return new Object[][]{
                {0, ANSWER_PRICE},
                {1, ANSWER_MULTIPLE_SCOOTERS},
                {2, ANSWER_RENTAL_TIME},
                {3, ANSWER_SCOOTER_FOR_TODAY},
                {4, EXTEND_THE_RENT},
                {5, ABOUT_THE_CHARGER},
                {6, ABOUT_CANCELING_AN_ORDER},
                {7, BEYOND_THE_MKAD},
        };

    }


    @Test
    public void checkContentOfFaqItemTest() {
        //  Открываем страницу
        mainPageFAQ.openPage();

        //  Скроллим к разделу FAQ
        mainPageFAQ.scrollToFAQ();

        //  Получаем список элементов FAQ
        List<WebElement> elements = mainPageFAQ.getFaqItems();

        //  Проверяем индекс
        mainPageFAQ.validateFaqItemIndex(faqItemIndex, elements.size());

        //  Кликаем по элементу
        mainPageFAQ.clickFaqItem(elements.get(faqItemIndex));

        // используем вспомогательный метод ожидания видимости элемента
        mainPageFAQ.waitForVisibility(mainPageFAQ.pathVisibleItemDesc);

        //  Проверяем текст ответа
        Assert.assertEquals(expectedText, driver.findElement(mainPageFAQ.pathVisibleItemDesc).getText());

    }
}

