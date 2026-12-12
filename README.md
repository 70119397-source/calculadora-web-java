# CalcJava Pro — Calculadora Web en Java 17

Aplicación web de calculadora aritmética desarrollada como proyecto de Evaluación Final para la asignatura **Construcción de Software (ASUC00947)** de la **Universidad Continental**.

## Arquitectura y Stack Tecnológico

* **Backend:** Java 17 (OpenJDK Temurin) + Javalin 6.1.3 (API REST ligera en puerto `8080`)
* **Frontend:** HTML5, CSS3 (diseño responsivo Glassmorphism) y JavaScript ES6+ con soporte de teclado físico
* **Gestión de Dependencias y Build:** Apache Maven (Maven Wrapper `mvnw`)
* **Pruebas Unitarias:** JUnit 5 (`org.junit.jupiter`)
* **Control de Versiones:** Git y GitHub con flujo de ramas `main` y `develop`
* **Contenerización y CI/CD:** Docker (construcción multi-etapa) y GitHub Actions

## Estructura del Proyecto

```text
calculadora-web-java/
├── .github/workflows/ci.yml       # Pipeline de Integración Continua
├── src/
│   ├── main/
│   │   ├── java/com/continental/calculadora/
│   │   │   ├── App.java                    # Servidor web y endpoint GET /api/calcular
│   │   │   └── CalculadoraService.java     # Lógica de negocio y validaciones
│   │   └── resources/public/
│   │       ├── index.html                  # Interfaz de usuario
│   │       ├── styles.css                  # Estilos visuales
│   │       └── script.js                   # Consumo de API, historial y teclado
│   └── test/
│       └── java/com/continental/calculadora/
│           └── CalculadoraServiceTest.java # Suite de 8 pruebas unitarias
├── Dockerfile                     # Imagen multi-etapa (Maven + JRE 17 Alpine)
├── .dockerignore
└── pom.xml