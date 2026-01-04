FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/microservice-b-0.0.1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
