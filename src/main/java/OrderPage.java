import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    public static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver driver;

    // Конструктор
    public OrderPage(WebDriver driver) {
        this.driver = driver;

    }

    //Кнопка "Заказать" из заголовка
    final By orderButtonHeader = By.xpath(".//button[@class='Button_Button__ra12g']");

    //Кнопка "Заказать" из раздела "Как это работает"
    final By orderButtonHowTo = By.xpath(".//div[contains(@class,'Home')]/button[text() = 'Заказать']");

    //Поле ввода Имени
    final By nameField = By.cssSelector("[placeholder='* Имя']");

    //Поле ввода Фамилии
    final By surnameField = By.cssSelector("[placeholder='* Фамилия']");

    //Поле ввода Адреса
    final By addressField = By.cssSelector("[placeholder='* Адрес: куда привезти заказ']");

    //Поле ввода Названия станции метро
    final By subwayStationField = By.cssSelector("[placeholder='* Станция метро']");

    //Поле ввода телефона
    final By phoneField = By.cssSelector("[placeholder='* Телефон: на него позвонит курьер']");

    //Кнопка Далее
    final By nextButtonForm = By.xpath(".//div[starts-with(@class, 'Order_NextButton')]/button");

    //Поле выбора даты
    final By dateField = By.cssSelector("[placeholder='* Когда привезти самокат']");

    //Поле выбора даты
    final By rentDropdown = By.cssSelector(".Dropdown-placeholder");

    //Выпадающее меню с вариантами длительности аренды
    final By dateDropdownMenu = By.cssSelector(".Dropdown-menu");

    //Кнопка "заказать"
    final By orderButtonForm = By.xpath(".//div[starts-with(@class, 'Order_Buttons')]/button[not(contains(@class,'Button_Inverted'))]");

    //Кнопка "да" -  подтверждения заказа в окне
    final By confirmButtonForm = By.xpath("//button[.='Да']");

    // Текст об успешном оформлении заказа во всплывающем окне
    final By orderSuccessMessage = By.xpath(".//div[starts-with(@class, 'Order_Modal')]//div[(starts-with(@class,'Order_ModalHeader'))]");


    /// Методы

    public void openPage() {
        driver.get(URL);
    }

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

    // Метод заполенния поля "Имя"
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    // Метод заполенния поля "Фамилия"
    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    // Метод заполенния поля "Адрес"
    public void setAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    // Метод для выбора станции метро
    public void setSubwayStation(String station) {
        // Кликаем по полю выбора станции метро
        driver.findElement(subwayStationField).click();

        // Вводим название станции метро
        driver.findElement(subwayStationField).sendKeys(station);

        // Ожидаем появления выпадающего списка станций
        waitForLoad(By.className("select-search__select"));

        // Кликаем по выподающему эхлементу
        driver.findElement(By.className("select-search__select")).click();

    }

    // Метод заполенния поля "Телефон"
    public void setPhone(String phoneNumber) {
        driver.findElement(phoneField).sendKeys(phoneNumber);
    }

    // Нажатие кнопки "Далее"
    public void clickNextButtonForm() {
        driver.findElement(nextButtonForm).click();
    }

    public void setDate(String date) {
        driver.findElement(dateField).sendKeys(date);

    }

    // Метод для выбора длительности аренды
    public void setRentDurationPicker(String rentDuration) {
        //  Клик по выпадающему списку
        driver.findElement(rentDropdown).click();

        //  Ожидание появления меню вариантов
        waitForLoad(dateDropdownMenu);

        //  Поиск и клик по нужному варианту
        driver.findElement(By.xpath("//div[text()=" + '"' + rentDuration + "\"]")).click();
    }

    // Метод для нажатия кнопки "Заказать" в форме для заказа
    public void clickOrderButtonForm() {
        driver.findElement(orderButtonForm).click();
    }

    // Метод для нажатия кнопки подтверждения заказа
    public void clickConfirmButtonForm() {
        driver.findElement(confirmButtonForm).click();
    }

    // Вспомогательный метод ожидания загрузки элементов
    public void waitForLoad(By fieldToAppear) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(fieldToAppear));
    }

    // Метод для заполнения первой страницы формы
    public void fillFirstPage(String name, String surname, String address, String subwayStation, String phone) {
        setName(name);
        setSurname(surname);
        setAddress(address);
        setSubwayStation(subwayStation);
        setPhone(phone);

    }

    // Метод для заполнения второй страницы формы
    public void fillSecondPage(String date, String duration) {
        // Устанавливаем дату
        setDate(date);
        // Ожидаем, пока поле даты станет доступным
        waitForLoad(dateField);
        // Отправляем нажатие клавиши RETURN для подтверждения даты
        driver.findElement(dateField).sendKeys(Keys.RETURN);
        // Ожидаем, пока выпадающее меню для выбора длительности аренды станет доступным
        waitForLoad(rentDropdown);
        // Выбор длительности аренды
        setRentDurationPicker(duration);
    }

    // Метод для получения сообщения об успешном оформлении заказа
        public String getOrderSuccessMessage () {
            waitForLoad(orderSuccessMessage);
            return this.driver.findElement(this.orderSuccessMessage).getText().trim();
        }
    }

