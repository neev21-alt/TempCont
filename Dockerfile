FROM maven:3.9.6-eclipse-termurin-17 AS build

WORKDIR/app

COPY..

RUN mvn clean package -DskipTests

FROM eclipse-termurin:17-jdk

WORKDIR/app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8030

ENTRYPOINT ["java","-jar","app.jar"]