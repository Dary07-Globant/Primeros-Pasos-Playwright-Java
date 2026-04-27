package com.Tests.ApiTest.PracticandoBDD;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("/features")
@ConfigurationParameter(
        key="cucumber.plugin",
        value = "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm," +
//                "pretty," +
                "html:target/cucumber-reports/cucumber.html"
)

public class CucumberTests {
    
}
