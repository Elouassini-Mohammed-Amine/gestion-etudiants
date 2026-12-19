package com.universite.gestion.cucumber;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Soit;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UiSteps {

    private WebDriver driver;
    private WebDriverWait wait;
    private String nomAjoute;

    private String baseUrl() {
        return System.getProperty("app.baseUrl", "http://localhost:8080");
    }

    @Before("@ui or @smoke")
    public void ouvrirNavigateur() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After("@ui or @smoke")
    public void fermerNavigateur() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void saisir(String id, String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        champ.clear();
        champ.sendKeys(valeur);
    }

    @Soit("je suis sur la page d'accueil")
    public void jeSuisSurLaPageDAccueil() {
        driver.get(baseUrl());
    }

    @Quand("j'ajoute depuis l'interface un étudiant avec un email unique")
    public void jAjouteUnEtudiantUnique() {
        String suffixe = String.valueOf(System.currentTimeMillis());
        nomAjoute = "Smoke " + suffixe;
        saisir("nom", nomAjoute);
        saisir("email", "smoke" + suffixe + "@univ.ma");

        By ajouterLocator = By.cssSelector("button[type='submit']");
        try {
            WebElement boutonAjouter = wait.until(
                ExpectedConditions.elementToBeClickable(ajouterLocator)
            );
            boutonAjouter.click();
        } catch (TimeoutException e) {
            System.err.println("URL actuelle : " + driver.getCurrentUrl());
            System.err.println("Titre page : " + driver.getTitle());
            System.err.println("Aperçu HTML : " + driver.getPageSource());
            throw e;
        }
    }

    @Alors("l'étudiant ajouté apparaît dans la liste affichée")
    public void lEtudiantAjouteApparait() {
        boolean present = wait.until(
            ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), nomAjoute)
        );
        assertTrue(present, "L'étudiant " + nomAjoute + " n'apparaît pas dans la liste.");
    }
}