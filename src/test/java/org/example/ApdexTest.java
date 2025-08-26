//Luiz Felipe Campos da Silva RM555591
package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ApdexTest {

    private static Apdex apdex;
    private static final float amostras = 555591;
    private String teste;

    @BeforeEach
    void setUp() {
        apdex = new Apdex();
    }

    @AfterEach
    void asserting() {
        assertNotEquals("Erro", teste, "Xiii, moio");
    }

    @Test
    void Inaceitável() {
        teste = apdex.ApdexCalc(amostras, 10, 10);
        System.out.println(teste);
    }
    @Test
    void Ruim() {
        teste = apdex.ApdexCalc(amostras, 138898, 208898);
        System.out.println(teste);
    }

    @Test
    void Razoável() {
        teste = apdex.ApdexCalc(amostras, 200000, 350000);
        System.out.println(teste);
    }

    @Test
    void Bom() {
        teste = apdex.ApdexCalc(amostras, 100000, 450000);
        System.out.println(teste);
    }

    @Test
    void Excelente() {
        teste = apdex.ApdexCalc(amostras, 10, 550000);
        System.out.println(teste);
    }
}