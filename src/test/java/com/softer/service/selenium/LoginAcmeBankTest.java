
package com.softer.service.selenium;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
    void shouldLoginSuccessfully() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje")))
                .getText();

        assertEquals("Bienvenido, admin", mensaje);
    }
    @Test
    void verificarCredencialesInvalidas() throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys("usuario123");
        driver.findElement(By.id("password")).sendKeys("clave123");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Credenciales inválidas", mensaje);
        Thread.sleep(3000);
    }
    @Test
    void verificarCamposVacios() throws InterruptedException {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Todos los campos son obligatorios", mensaje);
        Thread.sleep(3000);
    }
    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

}
