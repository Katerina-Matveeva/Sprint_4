import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class MainPageFAQ {
    public static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver driver;

    // Конструктор
    public MainPageFAQ(WebDriver driver) {
        this.driver = driver;

    }


    /// Кнопки "Заказать"

    //Кнопка "Заказать" из заголовка
    final By orderButtonHeader = By.xpath(".//button[@class='Button_Button__ra12g']");

    //Кнопка "Заказать" из раздела "Как это работает"
    final By orderButtonHowTo = By.xpath(".//div[contains(@class,'Home')]/button[text() = 'Заказать']");

    /// Методы для кнопок "Заказать"

    // Метод клика по кнопке "Закатать" из шапки сайта
    public void clickOrderButtonHeader() {
        driver.findElement(orderButtonHeader).click();
    }

    // Метод для скрола до кнопки "Заказать" из раздела "Как это работает"
    public void scrollToButtonHowTo() {
        WebElement element = driver.findElement(orderButtonHowTo);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // Метод клика по кнопке "Закатать" в разделе "Как это работает"
    public void clickOrderButtonHowTo() {
        driver.findElement(orderButtonHowTo).click();
    }

    // Метод для ожидания видимости и клика по кнопке "Заказать" в разделе "Как это работает"
    public void waitAndClickOrderButtonHowTo() {
        waitForVisibility(orderButtonHowTo);
        clickOrderButtonHowTo();
    }

    // Вспомогательный метод ожидания загрузки элементов
    public void waitForLoad(By fieldToAppear) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(fieldToAppear));
    }

    /// Локаторы для Раздела FAQ

    //Вопросы из FAQ
    final By pathAccordionItems = By.className("accordion__item");

    //Ответ на выбранный вопрос
    final By pathVisibleItemDesc = By.xpath("//*[@class='accordion__panel' and not(@hidden)]/p");


    /// Методы для FAQ

    public void openPage() {
        driver.get(URL);
    }

    public void scrollToFAQ() {
        WebElement element = driver.findElement(pathAccordionItems);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        waitForLoad(pathAccordionItems);
    }

    //// Вспомогательный метод ожидания видимости элемента ////
    public void waitForVisibility(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Метод для получения элементов FAQ
    public List<WebElement> getFaqItems() {
        waitForLoad(pathAccordionItems);
        return driver.findElements(pathAccordionItems);
    }
    // Метод для проверки индекса
    public void validateFaqItemIndex(int faqItemIndex, int size) {
        if (faqItemIndex < 0 || faqItemIndex >= size) {
            throw new IndexOutOfBoundsException("Invalid FAQ item index: " + faqItemIndex);
        }
    }
    // Метод для клика по элементу
    public void clickFaqItem(WebElement item) {
        item.click();
    }

}




