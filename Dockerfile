FROM openjdk:17
COPY ./target/World_Population-1.0-SNAPSHOT-jar-with-dependencies.jar /tmp
WORKDIR /tmp
ENTRYPOINT ["java", "-jar", "World_Population-1.0-SNAPSHOT-jar-with-dependencies.jar"]