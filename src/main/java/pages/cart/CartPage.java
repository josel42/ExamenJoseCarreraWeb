package pages.cart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartTitle = By.cssSelector("h1");
    private By totalPrice = By.cssSelector(".cart-total .value");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle)).getText();
    }

    public double getTotal() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice))
                .getText().replace("PEN", "").trim().replace(",", ".");
        return Double.parseDouble(text);
    }
    private By popupProductName = By.cssSelector(".cart-content .product-name");
    private By popupTotal = By.cssSelector(".cart-content .value");
    private By proceedToCheckoutBtn = By.cssSelector("a.btn.btn-primary");

    public double getPopupTotal() {
        String text = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(popupTotal))
                .getText()
                .replace("PEN", "")
                .trim()
                .replace(",", ".");
        return Double.parseDouble(text);
    }

    public void proceedToCheckoutFromPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutBtn)).click();
    }
    public String getPopupProductName() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(popupProductName)
        ).getText();
    }
    private By cartTotal = By.cssSelector(".cart-summary .cart-total .value");

    public String getCartTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTitle)
        ).getText();
    }

    public double getCartTotal() {
        String text = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(cartTotal))
                .getText()
                .replace("PEN", "")
                .trim()
                .replace(",", ".");
        return Double.parseDouble(text);
    }

}