import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;


public class MainPageFAQ {
    public static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver driver;

    // Конструктор
    public MainPageFAQ(WebDriver driver) {
        this.driver = driver;

    }


    /// Лкаторы для Раздела FAQ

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
    }

    // Метод для получения элементов FAQ
    public List<WebElement> getFaqItems() {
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




