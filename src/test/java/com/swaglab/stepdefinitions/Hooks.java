package com.swaglab.stepdefinitions;

import com.swaglab.utils.JsonDataReader;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        Serenity.recordReportData()
                .withTitle("Información del Escenario")
                .andContents("Nombre: " + scenario.getName() +
                        "\nTags: " + scenario.getSourceTagNames());

        System.out.println("=================================================");
        System.out.println("Iniciando escenario: " + scenario.getName());
        System.out.println("=================================================");
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            driver = ThucydidesWebDriverSupport.getDriver();

            if (scenario.isFailed()) {
                final byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot de Error");

                System.err.println("Escenario FALLÓ: " + scenario.getName());
            } else {
                System.out.println("Escenario EXITOSO: " + scenario.getName());
            }

            Serenity.recordReportData()
                    .withTitle("Resultado del Escenario")
                    .andContents("Estado: " + scenario.getStatus() +
                            "\nDuración: " + getDuration(scenario));

        } catch (Exception e) {
            System.err.println("Error en tearDown: " + e.getMessage());
        } finally {
            System.out.println("=================================================\n");
        }
    }

    @Before("@mobile")
    public void setUpMobile(Scenario scenario) {
        System.out.println("Configurando timeouts para pruebas mobile...");

        try {
            Thread.sleep(2000);

            driver = ThucydidesWebDriverSupport.getDriver();

            int implicitWait = JsonDataReader.getImplicitWait();

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(implicitWait));

            System.out.println("Timeouts configurados correctamente");

        } catch (Exception e) {
            System.err.println("Error configurando timeouts: " + e.getMessage());
        }
    }

    private String getDuration(Scenario scenario) {
        try {
            return "Completado";
        } catch (Exception e) {
            return "No disponible";
        }
    }
}