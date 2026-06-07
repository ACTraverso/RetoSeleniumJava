
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage extends BasePage {

    private By home = By.id("home-page");
    private By userStatus = By.id("user-status");
    private By promoBtn = By.id("promotion-button");
    private By promoMsg = By.id("promotion-message");
    private By logout = By.id("logout-button");
    private By navRegister = By.id("nav-register");

    public HomePage(WebDriver driver) { super(driver); }
    
    public boolean isUserLogged() {
        return getText(userStatus).contains("Admin logado");
    }
      
    public boolean waitForLogoutVisible() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(logout))
            .isDisplayed();
    }

    public boolean waitForHome() {
       return new WebDriverWait(driver, Duration.ofSeconds(5))
           .until(ExpectedConditions.visibilityOfElementLocated(home)).isDisplayed();
    }
   
    public void goToRegister() {
        click(navRegister);
    }

    public void clickPromo() {
        click(promoBtn);
    }

    public boolean promoVisible() {
        return isDisplayed(promoMsg);
    }
    
    public void logout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(logout));
        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
    }

   // public void logout() {
   //     click(logout);
   // }
}
