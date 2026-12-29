FROM eclipse-temurin:25-jre-alpine

COPY target/*-uber.jar /app.jar

USER 0

ENTRYPOINT ["java", "-jar", "/app.jar", "--spring.profiles.active=local"]
