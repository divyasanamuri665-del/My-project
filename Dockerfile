# Use official Java runtime as base image
FROM openjdk:11-jre-slim

# Set working directory
WORKDIR /app

# Copy the JAR file to container
COPY target/java-maven-app-1.0.0-jar-with-dependencies.jar /app/app.jar

# Expose port (optional - for future enhancements)
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
