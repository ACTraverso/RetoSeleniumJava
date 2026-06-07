
package pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {

    private By user = By.id("login-username");
    private By pass = By.id("login-password");
    private By btn = By.id("login-submit");
    private By loginPage = By.id("login-page");
    private By userStatus = By.id("user-status");

    public LoginPage(WebDriver driver) { super(driver); }

    public void login(String u, String p) {
        write(user, u);
        write(pass, p);
        click(btn);
    }

    public boolean isLoginVisible() {
        return isDisplayed(loginPage);
    }

    public boolean isUserLogged() {
        return getText(userStatus).contains("Deslogado");
    }
}
