FROM amazoncorretto:17-al2-native-jdk
VOLUME /user/local/docker
ARG JAR_FILE=/target/api-portal-operaciones-gw*.jar
COPY ${JAR_FILE} app-docker.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app-docker.jar"]
