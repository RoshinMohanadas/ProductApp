FROM openjdk:21-ea-oraclelinux8

COPY target/product-app.jar /app/product-app.jar

WORKDIR /app

ENTRYPOINT ["java", "-jar", "product-app.jar"]
