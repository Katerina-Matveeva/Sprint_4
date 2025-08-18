import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


@RunWith(Parameterized.class)
public class MainPageAccordionTest extends BaseTest {

    final int faqItemIndex;
    final String expectedText;

    public MainPageAccordionTest(int faqItemIndex, String expectedText) {
        this.faqItemIndex = faqItemIndex;
        this.expectedText = expectedText;
    }

    public static final String EXPECTED_ANSWER_0 = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
    public static final String EXPECTED_ANSWER_1 = "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
    public static final String EXPECTED_ANSWER_2 = "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
    public static final String EXPECTED_ANSWER_3 = "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
    public static final String EXPECTED_ANSWER_4 = "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.";
    public static final String EXPECTED_ANSWER_5 = "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
    public static final String EXPECTED_ANSWER_6 = "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.";
    public static final String EXPECTED_ANSWER_7 = "Да, обязательно. Всем самокатов! И Москве, и Московской области.";


    @Parameterized.Parameters
    public static Object[][] getTextData() {
        return new Object[][]{
                {0, EXPECTED_ANSWER_0},
                {1, EXPECTED_ANSWER_1},
                {2, EXPECTED_ANSWER_2},
                {3, EXPECTED_ANSWER_3},
                {4, EXPECTED_ANSWER_4},
                {5, EXPECTED_ANSWER_5},
                {6, EXPECTED_ANSWER_6},
                {7, EXPECTED_ANSWER_7},
        };

    }


    @Test
    public void checkContentOfFirstFaqItem() {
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
        //  Ожидаем, пока ответ станет видимым
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainPageFAQ.pathVisibleItemDesc));
        //  Проверяем текст ответа
        Assert.assertEquals(expectedText, driver.findElement(mainPageFAQ.pathVisibleItemDesc).getText());
    }
}

