FROM amazoncorretto:25.0.1-al2023-headless
WORKDIR /app
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]