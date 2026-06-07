
package pages;

import org.openqa.selenium.*;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void write(By loc, String text) {
        driver.findElement(loc).sendKeys(text);
    }

    protected void click(By loc) {
        driver.findElement(loc).click();
    }

    protected String getText(By loc) {
        return driver.findElement(loc).getText();
    }

    public boolean isDisplayed(By loc) {
        return driver.findElement(loc).isDisplayed();
    }

}
