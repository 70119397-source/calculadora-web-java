package com.continental.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pruebas Unitarias - CalculadoraService")
class CalculadoraServiceTest {

    private CalculadoraService calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraService();
    }

    @Test
    @DisplayName("CP-01: Suma de dos números enteros positivos")
    void testSumarPositivos() {
        double resultado = calculadora.sumar(15, 25);
        assertEquals(40.0, resultado, 0.0001, "15 + 25 debe ser igual a 40");
    }

    @Test
    @DisplayName("CP-02: Suma con números negativos y decimales")
    void testSumarNegativosYDecimales() {
        double resultado = calculadora.sumar(-10.5, 4.2);
        assertEquals(-6.3, resultado, 0.0001, "-10.5 + 4.2 debe ser igual a -6.3");
    }

    @Test
    @DisplayName("CP-03: Resta de dos números")
    void testRestar() {
        double resultado = calculadora.restar(50, 18);
        assertEquals(32.0, resultado, 0.0001, "50 - 18 debe ser igual a 32");
    }

    @Test
    @DisplayName("CP-04: Multiplicación de dos números y multiplicación por cero")
    void testMultiplicar() {
        assertEquals(42.0, calculadora.multiplicar(7, 6), 0.0001);
        assertEquals(0.0, calculadora.multiplicar(125.5, 0), 0.0001);
    }

    @Test
    @DisplayName("CP-05: División exacta y decimal")
    void testDividir() {
        assertEquals(5.0, calculadora.dividir(20, 4), 0.0001);
        assertEquals(2.5, calculadora.dividir(5, 2), 0.0001);
    }

    @Test
    @DisplayName("CP-06: División entre cero debe lanzar ArithmeticException")
    void testDividirEntreCero() {
        ArithmeticException excepcion = assertThrows(
                ArithmeticException.class,
                () -> calculadora.dividir(8, 0),
                "Dividir entre cero debe lanzar ArithmeticException"
        );
        assertEquals("No es posible dividir entre cero.", excepcion.getMessage());
    }

    @Test
    @DisplayName("CP-07: Método despachador calcular() con nombres y símbolos")
    void testCalcularDespachador() {
        assertEquals(12.0, calculadora.calcular(8, 4, "sumar"), 0.0001);
        assertEquals(12.0, calculadora.calcular(8, 4, "+"), 0.0001);
        assertEquals(4.0, calculadora.calcular(8, 4, "restar"), 0.0001);
        assertEquals(32.0, calculadora.calcular(8, 4, "*"), 0.0001);
        assertEquals(2.0, calculadora.calcular(8, 4, "/"), 0.0001);
    }

    @Test
    @DisplayName("CP-08: Operación no soportada o nula debe lanzar IllegalArgumentException")
    void testOperacionInvalida() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(5, 3, "potencia"));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(5, 3, ""));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(5, 3, null));
    }
}