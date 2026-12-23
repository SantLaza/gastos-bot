
FROM eclipse-temurin:17-jdk AS build


WORKDIR /app


COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .


RUN chmod +x mvnw && ./mvnw -B dependency:go-offline


COPY src src


RUN ./mvnw -B package -DskipTests


FROM eclipse-temurin:17-jre

WORKDIR /app


RUN useradd --system --no-create-home gastos


COPY --from=build /app/target/gastos-bot-*.jar app.jar


USER gastos


EXPOSE 8080


ENTRYPOINT ["java", "-jar", "app.jar"]


