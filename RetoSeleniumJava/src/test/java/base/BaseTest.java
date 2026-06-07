
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    protected WebDriver driver;

    String baseUrl = "file:///C:/Users/actraverso/OneDrive%20-%20Indra/Nueva%20carpeta/Videos/SeleniumWebdriver/P4_Automa%C3%A7%C3%A3oSeleniumWebdriver/desafio_final_selenium_java.html";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get(baseUrl);
    }

    @AfterEach
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}
