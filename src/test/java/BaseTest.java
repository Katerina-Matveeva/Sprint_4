import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

   protected WebDriver driver;
   protected MainPageFAQ mainPageFAQ;
   protected OrderPage orderPage;

    @Before
    public void startUp() {
        WebDriverManager.chromedriver().setup();
        this.driver = new ChromeDriver();

      // WebDriverManager.firefoxdriver().setup();
      // driver = new FirefoxDriver();

        mainPageFAQ = new MainPageFAQ(driver);
        orderPage = new OrderPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}