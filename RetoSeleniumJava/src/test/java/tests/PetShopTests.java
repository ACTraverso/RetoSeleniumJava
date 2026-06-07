
package tests;

import base.BaseTest;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import pages.*;

public class PetShopTests extends BaseTest {

    @Test
    public void loginExitoso() {
        LoginPage login = new LoginPage(driver);
        login.login("admin","123456");
        HomePage home = new HomePage(driver);
        Assertions.assertTrue(home.isUserLogged());
        Assertions.assertTrue(home.waitForLogoutVisible());
    }

    @Test
    public void loginInvalido() {
        LoginPage login = new LoginPage(driver);
        login.login("admin","wrong");
        Assertions.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());
    }

    @Test
    public void logout() {
        LoginPage login = new LoginPage(driver);
        login.login("admin","123456");
        HomePage home = new HomePage(driver);
        home.logout();
        Assertions.assertTrue(login.isLoginVisible());
        Assertions.assertTrue(login.isUserLogged());
    }
    
    @Test
    public void navegarDeHomeACadastro() {
        LoginPage login = new LoginPage(driver);
        login.login("admin","123456");
        driver.findElement(By.id("nav-register")).click();
        RegisterPage register = new RegisterPage(driver);
        register.waitForPage();
        Assertions.assertTrue(register.isCadastroTitleVisible());
        Assertions.assertTrue(register.isPetsCadastradosVisible());
        Assertions.assertTrue(register.isSaveButtonVisible());
        Assertions.assertTrue(register.isClearButtonVisible());
        Assertions.assertTrue(register.isPetsTableVisible());
        Assertions.assertTrue(register.isDisplayed(By.id("register-page")));
    }

    @Test
    public void navegarDeCadastroAHome() {
        LoginPage login = new LoginPage(driver);
        login.login("admin", "123456");
        driver.findElement(By.id("nav-register")).click();
        RegisterPage register = new RegisterPage(driver);
        register.waitForPage();
        driver.findElement(By.id("nav-home")).click();
        HomePage home = new HomePage(driver);
        home.waitForHome();
        Assertions.assertTrue(home.isUserLogged());
        Assertions.assertTrue(home.waitForLogoutVisible());
        Assertions.assertTrue(home.isDisplayed(By.id("home-page")));
    }

 //   @Test
 //   public void promocion() {
 //   }

  //  @Test
  //  public void altaMascota() {
   // }
}
