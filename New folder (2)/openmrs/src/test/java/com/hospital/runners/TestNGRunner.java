package com.hospital.runners;

//package com.hospital.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features", // Path to your feature files
    glue = "com.hospital.stepdefinitions", // Package containing your step definitions
    plugin = {"pretty", "html:target/cucumber-reports.html"} // Plugins for reporting
    //tags="@Tag5"
    
)
public class TestNGRunner extends AbstractTestNGCucumberTests {
}
