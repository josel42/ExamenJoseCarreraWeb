package pages.home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By loginLink = By.cssSelector("a[title='Iniciar sesión']");
    private By clothesCategory = By.linkText("Clothes");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://qalab.bensg.com/store");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink));
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void goToCategory(String category) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(category))).click();
    }
}
