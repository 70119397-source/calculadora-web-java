package com.continental.calculadora;

import io.javalin.Javalin;
import io.javalin.http.HttpStatus;
import java.util.Map;

public class App {

    public static void main(String[] args) {
        CalculadoraService servicio = new CalculadoraService();

        int puerto = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(puerto);

        app.get("/api/calcular", ctx -> {
            try {
                String paramA = ctx.queryParam("a");
                String paramB = ctx.queryParam("b");
                String operacion = ctx.queryParam("op");

                if (paramA == null || paramB == null || operacion == null) {
                    ctx.status(HttpStatus.BAD_REQUEST)
                       .json(Map.of("error", "Faltan parámetros requeridos (a, b, op)."));
                    return;
                }

                double a = Double.parseDouble(paramA);
                double b = Double.parseDouble(paramB);
                double resultado = servicio.calcular(a, b, operacion);

                ctx.json(Map.of(
                        "a", a,
                        "b", b,
                        "operacion", operacion,
                        "resultado", resultado
                ));
            } catch (NumberFormatException e) {
                ctx.status(HttpStatus.BAD_REQUEST)
                   .json(Map.of("error", "Los operandos deben ser valores numéricos válidos."));
            } catch (ArithmeticException | IllegalArgumentException e) {
                ctx.status(HttpStatus.BAD_REQUEST)
                   .json(Map.of("error", e.getMessage()));
            }
        });

        System.out.println("Servidor Calculadora Web Java iniciado en http://localhost:" + puerto);
    }
}