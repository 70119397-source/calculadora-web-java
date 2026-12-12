# ==========================================
# ETAPA 1: Compilación y pruebas con Maven
# ==========================================
FROM maven:3.9.9-eclipse-temurin-17-alpine AS build

WORKDIR /app

# Copiamos primero el pom.xml para aprovechar la caché de dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos el código fuente y las pruebas unitarias
COPY src ./src

# Compilamos, ejecutamos las pruebas JUnit 5 y empaquetamos el JAR
RUN mvn clean package

# ==========================================
# ETAPA 2: Imagen ligera de ejecución (JRE)
# ==========================================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiamos exclusivamente el JAR ejecutable generado en la Etapa 1
COPY --from=build /app/target/calculadora-web.jar app.jar

# Exponemos el puerto donde escucha Javalin
EXPOSE 8080

# Comando de inicio del contenedor
ENTRYPOINT ["java", "-jar", "app.jar"]