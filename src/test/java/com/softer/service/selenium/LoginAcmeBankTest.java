
package com.softer.service.selenium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.nio.file.Paths;

public class LoginAcmeBankTest {
    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String ruta = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath().toUri().toString();

        driver.get(ruta);
    }

    @Test
    void verificarPaginaLogin() {
        System.out.println("Página abierta: " + driver.getTitle());
    }
}
