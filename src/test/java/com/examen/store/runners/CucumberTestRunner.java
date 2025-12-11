package com.examen.store.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.examen.store.steps",
        plugin = {"pretty"},
        monochrome = true
)
public class CucumberTestRunner {
}
