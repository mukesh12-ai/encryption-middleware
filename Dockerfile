# Stage 1: Runtime only (no Maven build here)
FROM amazoncorretto:17-alpine AS runtime

# Set working directory
WORKDIR /app

# Copy only the built JAR from your local target folder
COPY target/encryption-middleware-1.0.0.jar app.jar

# Expose the Spring Boot default port
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
