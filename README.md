
# Java Portfolio (Spring Boot + Thymeleaf)

A minimal, fast portfolio site built with **Java 17**, **Spring Boot**, and **Thymeleaf**. Perfect for hosting on **GitHub** (as a repo) or deploying to **Render/Heroku/Azure App Service**. You can also containerize it.

## Run locally
```bash
mvn spring-boot:run
# then open http://localhost:8080
```

## Build jar
```bash
mvn -q -DskipTests package
java -jar target/portfolio-0.0.1-SNAPSHOT.jar
```

## Deploy options
- **Render/Heroku/Azure App Service:** push this repo and use `mvn spring-boot:run` or the built jar as the start command.
- **Docker:**
```Dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/portfolio-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
```

## Customize
- Update content in `SiteController` (name, role, skills)
- Edit templates in `src/main/resources/templates/`
- Add more routes/controllers for blog or detailed case studies
