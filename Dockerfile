# Deliberately old base image with known OS vulnerabilities, for Snyk Container testing.
FROM eclipse-temurin:17.0.4_8-jre-focal

WORKDIR /app
COPY target/snyk-remediation-test-1.0.0-SNAPSHOT.war /app/app.war

EXPOSE 8080
CMD ["java", "-jar", "/app/app.war"]
