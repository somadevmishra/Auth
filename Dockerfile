
# Use Java 21 runtime
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /auth

# Copy Spring Boot jar
COPY target/*.jar app.jar

# Expose application port
EXPOSE 9090

# Start application
ENTRYPOINT ["java", "-jar", "app.jar"]
