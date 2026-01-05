# Use official OpenJDK 11 image as the base image
FROM openjdk:11-jdk-slim

# Set working directory
WORKDIR /app

# Copy the Maven configuration file
COPY pom.xml .

# Copy the source code
COPY src ./src

# Copy the Maven wrapper
COPY mvnw .
COPY .mvn .mvn

# Make the Maven wrapper executable
RUN chmod +x ./mvnw

# Package the application
RUN ./mvnw package -DskipTests

# Use the jar file as the entrypoint
ENTRYPOINT ["java","-jar","/app/target/prescription-0.0.1-SNAPSHOT.jar"]

# Expose the port the app runs on
EXPOSE 8081