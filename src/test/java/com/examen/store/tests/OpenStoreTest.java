package com.examen.store.tests;

import com.examen.store.DriverFactory;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class OpenStoreTest {

    @Test
    public void openHomePage() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://qalab.bensg.com/store");
        DriverFactory.quitDriver();
    }
}
