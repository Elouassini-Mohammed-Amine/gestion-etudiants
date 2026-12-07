package com.universite.gestion;

import com.universite.gestionetudiants.GestionEtudiantsApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = GestionEtudiantsApplication.class)
@ActiveProfiles("test")
class GestionApplicationTests {

    @Test
    void lApplicationDemarre() {
    }
}
