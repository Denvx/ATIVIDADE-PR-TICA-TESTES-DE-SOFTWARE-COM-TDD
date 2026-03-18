package com.example.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {

    @Test
    public void testSoma() {
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(2, 3);
        assertEquals(5, resultado);
    }

    @Test
    public void testSomaComNumerosNegativos() {
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(5, -3);
        assertEquals(2, resultado);
    }

    @Test
    public void testSubtracao() {
        Calculadora calc = new Calculadora();
        int resultado = calc.subtrair(10, 4);
        assertEquals(6, resultado);
    }

    @Test
    public void testMultiplicacao() {
        Calculadora calc = new Calculadora();
        int resultado = calc.multiplicar (7, 2); // Exemplo de multiplicação usando a soma
        assertEquals(14, resultado);
    }

    @Test
    public void testDivisao() {
        Calculadora calc = new Calculadora();
        int resultado = calc.dividir(10, 2); // Exemplo de divisão usando a subtração
        assertEquals(5, resultado);
    }

    @Test
    public void testDivisaoPorZero() {
        Calculadora calc = new Calculadora();
        try {
            calc.dividir(10, 0);
        } catch (ArithmeticException e) {
            assertEquals("Divisão por zero não é permitida", e.getMessage());
        }
    }
}
