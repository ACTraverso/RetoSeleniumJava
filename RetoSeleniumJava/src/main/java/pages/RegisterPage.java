
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class RegisterPage extends BasePage {

    private By page = By.id("register-page");
    private By save = By.id("save-pet-button");
    private By clear = By.id("clear-form-button");
    private By table = By.id("pets-table-body");
    private By navHome = By.id("nav-home");
    private By title = By.xpath("//h2[contains(text(),'Cadastro de Pets')]");
    private By petsTitle = By.xpath("//h2[contains(text(),'Pets Cadastrados')]");

    public RegisterPage(WebDriver driver) { super(driver); }

    public void goToHome() {
        click(navHome);
    }

    public void waitForPage() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(page));
    }

    public boolean isCadastroTitleVisible() {
        return isDisplayed(title);
    }
    
    public boolean isSaveButtonVisible() {
        return isDisplayed(save);
    }

    public boolean isClearButtonVisible() {
        return isDisplayed(clear);
    }

    public boolean isPetsCadastradosVisible() {
        return isDisplayed(petsTitle);
    }

    public boolean isPetsTableVisible() {
        return isDisplayed(table);
    }

}
