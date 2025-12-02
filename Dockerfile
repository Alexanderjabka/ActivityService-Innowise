FROM gradle:8.10-jdk17 AS builder
WORKDIR /workspace
COPY build.gradle.kts settings.gradle.kts ./
COPY gradle gradle
COPY src src
COPY gradlew gradlew
RUN chmod +x gradlew
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /workspace/build/libs/*.jar /app/activity-service.jar
EXPOSE 8085
ENTRYPOINT ["java","-jar","/app/activity-service.jar"]





