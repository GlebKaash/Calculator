FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml ./
COPY .mvn/settings.xml .mvn/settings.xml
COPY src/ src/
COPY tests/ tests/
RUN mvn --batch-mode --no-transfer-progress --settings .mvn/settings.xml clean verify

FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app
LABEL org.opencontainers.image.source="https://github.com/GlebKaash/Calculator"
COPY --from=build /app/target/calculator-1.0.0.jar /app/calculator.jar
USER 10001:10001
ENTRYPOINT ["java", "-jar", "/app/calculator.jar"]
