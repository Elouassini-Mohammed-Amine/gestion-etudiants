package com.universite.gestion.e2e;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.universite.gestion.repository.EtudiantRepository;
import com.universite.gestionetudiants.GestionEtudiantsApplication;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(
        classes = GestionEtudiantsApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ActiveProfiles("test")
class EtudiantSeleniumTest {

    @LocalServerPort
    private int port;

    @Autowired
    private EtudiantRepository repository;

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void ajoutEtAffichageEtudiantDansNavigateur() {
        driver.get("http://localhost:" + port + "/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement champNom = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nom")));
        WebElement champEmail = driver.findElement(By.id("email"));
        WebElement bouton = driver.findElement(By.id("btn-ajouter"));

        champNom.sendKeys("Karim Bennani");
        champEmail.sendKeys("karim@univ.ma");
        bouton.click();

        WebElement liste = driver.findElement(By.id("liste-etudiants"));
        wait.until(ExpectedConditions.textToBePresentInElement(liste, "Karim Bennani"));
        assertTrue(liste.getText().contains("Karim Bennani"));
    }
}
