package com.examen.store.steps;

import com.examen.store.DriverFactory;
import io.cucumber.java.es.Entonces;
import pages.cart.CartPage;
import pages.home.HomePage;
import pages.login.LoginPage;
import pages.product.ProductListPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;

public class ProductSteps {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private ProductListPage productListPage;
    private CartPage cartPage;

    private String firstProductName;
    private double unitPrice;
    private double expectedTotal;

    @Dado("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        productListPage = new ProductListPage(driver);
        cartPage = new CartPage(driver);
        homePage.open();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        homePage.clickLogin();
        loginPage.login(usuario, clave);
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoACategoriaYSubcategoria(String categoria, String subcategoria) {
        homePage.goToCategory(categoria);
        productListPage.goToSubcategory(subcategoria);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        firstProductName = productListPage.getFirstProductName();
        unitPrice = productListPage.addFirstProductWithQuantity(cantidad);
        expectedTotal = unitPrice * cantidad;
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        String popupName = cartPage.getPopupProductName();
        org.junit.Assert.assertEquals(firstProductName, popupName);
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        double popupTotal = cartPage.getPopupTotal();
        org.junit.Assert.assertEquals(expectedTotal, popupTotal, 0.01);
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        cartPage.proceedToCheckoutFromPopup();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        String title = cartPage.getCartTitle();
        org.junit.Assert.assertTrue(title.toLowerCase().contains("carrito"));
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        double cartTotal = cartPage.getCartTotal();
        org.junit.Assert.assertEquals(expectedTotal, cartTotal, 0.01);
    }
    @Entonces("valido que no ingreso a la pagina principal")
    public void validoQueNoIngresoALaPaginaPrincipal() {
        org.junit.Assert.assertFalse(loginPage.isLoggedIn());
    }

    @Entonces("valido que no se puede continuar con la compra")
    public void validoQueNoSePuedeContinuarConLaCompra() {
        org.junit.Assert.assertFalse(productListPage.isCategoryAvailable("Autos"));
    }

}
