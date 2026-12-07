package com.universite.gestion.cucumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import io.cucumber.java.Before;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Et;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import java.util.Arrays;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

public class EtudiantStepDefinitions {

    @Autowired
    private EtudiantRepository repository;

    @LocalServerPort
    private int port;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();
    private int dernierCode;
    private String dernierCorps;

    private String url() {
        return "http://localhost:" + port + "/api/etudiants";
    }

    @Before
    public void nettoyer() {
        repository.deleteAll();
    }

    @Étantdonné("un \u00e9tudiant existe avec le nom {string} et l'email {string}")
    public void creerEtudiant(String nom, String email) {
        repository.save(new Etudiant(nom, email));
    }

    @Quand("j'ajoute un \u00e9tudiant avec le nom {string} et l'email {string}")
    public void ajouterEtudiant(String nom, String email) {
        try {
            ResponseEntity<String> rep = restTemplate.postForEntity(
                    url(),
                    Map.of("nom", nom, "email", email),
                    String.class
            );
            dernierCode = rep.getStatusCode().value();
            dernierCorps = rep.getBody();
        } catch (HttpStatusCodeException ex) {
            dernierCode = ex.getStatusCode().value();
            dernierCorps = ex.getResponseBodyAsString();
        }
    }

    @Alors("le code de r\u00e9ponse est {int}")
    public void verifierCode(int attendu) {
        assertEquals(attendu, dernierCode);
    }

    @Et("la liste des \u00e9tudiants contient {string}")
    public void verifierListe(String nom) {
        Etudiant[] liste = restTemplate.getForObject(url(), Etudiant[].class);
        assertTrue(Arrays.stream(liste).anyMatch(e -> e.getNom().equals(nom)));
    }

    @Et("le message d'erreur est {string}")
    public void verifierErreur(String attendu) throws Exception {
        Map<?, ?> body = mapper.readValue(dernierCorps, Map.class);
        assertEquals(attendu, body.get("message"));
    }
}
