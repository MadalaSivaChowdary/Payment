FROM openjdk:17-jdk-alpine
EXPOSE 8084
COPY target/payment-service.jar payment-service.jar
ENTRYPOINT ["java","-jar","payment-service.jar","--spring.profiles.active=docker"]