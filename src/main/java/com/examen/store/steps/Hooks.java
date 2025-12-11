package com.examen.store.steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.examen.store.DriverFactory;
import com.examen.store.report.ExtentReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private static ExtentReports extent = ExtentReportManager.getInstance();

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);
    }

    @After
    public void afterScenario(Scenario scenario) {
        ExtentTest extentTest = test.get();
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            extentTest.fail("Escenario fallido: " + scenario.getName());
            // aquí podrías adjuntar la captura en el reporte
        } else {
            extentTest.pass("Escenario pasado: " + scenario.getName());
        }
        extent.flush();
        DriverFactory.quitDriver();
    }
}
