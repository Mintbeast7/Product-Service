# Use official OpenJDK 21 base image (lightweight JDK environment)
FROM eclipse-temurin:21-jdk 

# Set working directory inside the container
# All commands will run inside /app folder
WORKDIR /app 

# Copy the built JAR file from local target folder
# and rename it as app.jar inside the container
COPY target/*.jar app.jar

# Expose port 8761 (Eureka Server port)
# This tells Docker that the container listens on this port
EXPOSE 8761 

# Command to run when container starts
# It runs the Spring Boot JAR file
ENTRYPOINT ["java","-jar","app.jar"]
