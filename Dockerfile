FROM eclipse-temurin:27-jre-alpine

COPY target/*-uber.jar /app.jar

USER 0

ENTRYPOINT ["java", "--enable-native-access=ALL-UNNAMED", "-jar", "/app.jar", "--spring.profiles.active=dev"]
