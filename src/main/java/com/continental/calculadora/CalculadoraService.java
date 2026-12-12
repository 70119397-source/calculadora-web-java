package com.continental.calculadora;

public class CalculadoraService {

    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No es posible dividir entre cero.");
        }
        return a / b;
    }

    public double calcular(double a, double b, String operacion) {
        if (operacion == null || operacion.isBlank()) {
            throw new IllegalArgumentException("Debe especificar una operación válida.");
        }

        return switch (operacion.toLowerCase()) {
            case "sumar", "+" -> sumar(a, b);
            case "restar", "-" -> restar(a, b);
            case "multiplicar", "*" -> multiplicar(a, b);
            case "dividir", "/" -> dividir(a, b);
            default -> throw new IllegalArgumentException("Operación no soportada: " + operacion);
        };
    }
}