package pages.product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductListPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By menSubcategoryLink = By.linkText("Men");
    private By firstProduct = By.cssSelector(".product-miniature");
    private By firstProductPrice = By.cssSelector(".product-miniature .price");
    private By addToCartButton = By.cssSelector(".product-miniature a.ajax_add_to_cart_button");

    public ProductListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToSubcategory(String subcategory) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(subcategory))).click();
    }

    public double getFirstProductPrice() {
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductPrice));
        String priceText = priceElement.getText().replace("PEN", "").trim().replace(",", ".");
        return Double.parseDouble(priceText);
    }

    public void addFirstProductToCart(int quantity) {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
        WebElement addButton = product.findElement(By.cssSelector("a[title='Añadir al carrito']"));
        addButton.click();
        // luego ajustaremos la cantidad y validación del popup
    }
    public double addFirstProductWithQuantity(int quantity) {
        // Precio unitario del primer producto
        WebElement firstProductElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".product-miniature")));
        WebElement priceElement = firstProductElement.findElement(
                By.cssSelector(".price"));
        String priceText = priceElement.getText()
                .replace("PEN", "")
                .trim()
                .replace(",", ".");
        double unitPrice = Double.parseDouble(priceText);

        // Abrir detalle del producto
        firstProductElement.click();

        // Cambiar cantidad a 'quantity'
        WebElement quantityInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("quantity_wanted")));
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(quantity));

        // Clic en botón "Añadir al carrito"
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button.add-to-cart")));
        addToCartBtn.click();

        return unitPrice;
    }
    public String getFirstProductName() {
        WebElement firstProductElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".product-miniature")));
        return firstProductElement.findElement(By.cssSelector(".product-title a")).getText();
    }
    public boolean isCategoryAvailable(String category) {
        return !driver.findElements(By.linkText(category)).isEmpty();
    }

}