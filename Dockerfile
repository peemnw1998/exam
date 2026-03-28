FROM eclipse-temurin:17-jdk-alpine
EXPOSE 8095
COPY target/exam.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]