# Build the executable JAR and extract Spring Boot layers.
FROM maven:3.9.11-eclipse-temurin-21 AS build
WORKDIR /build
COPY was/app/pom.xml ./pom.xml
RUN mvn -B dependency:go-offline
COPY was/app/src ./src
RUN mvn -B package -DskipTests
RUN java -Djarmode=tools -jar target/harupyo.jar extract --layers --destination extracted

# Only the extracted runtime files are copied into the final JRE image.
FROM eclipse-temurin:21-jre-noble
WORKDIR /app
COPY --from=build /build/extracted/dependencies/ ./
COPY --from=build /build/extracted/spring-boot-loader/ ./
COPY --from=build /build/extracted/snapshot-dependencies/ ./
COPY --from=build /build/extracted/application/ ./
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/harupyo.jar"]
