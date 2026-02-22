# Kafka Producer & Consumer Spring Boot Example

This repository contains two Spring Boot applications:
- **producer**: Produces messages to a Kafka topic via a REST API.
- **consumer**: Consumes messages from a Kafka topic.

## Prerequisites
- Java 21+
- Maven 3.6+
- [Apache Kafka](https://kafka.apache.org/quickstart) running locally (default: `localhost:9092`)

## Project Structure
```
producer/
  producer/      # Producer Spring Boot app
  consumer/      # Consumer Spring Boot app
```

---

## 1. Running Kafka Locally

1. **Start Zookeeper**
   ```sh
   bin/zookeeper-server-start.sh config/zookeeper.properties
   ```
2. **Start Kafka Broker**
   ```sh
   bin/kafka-server-start.sh config/server.properties
   ```
3. **Create a topic (e.g., 'test')**
   ```sh
   bin/kafka-topics.sh --create --topic test --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
   ```

---

## 2. Build and Run Producer

```
cd producer/producer
mvn clean package
java -jar target/producer-0.0.1-SNAPSHOT.war
```

### API Usage
- **POST** `/api/producer/send?topic=test&message=HelloKafka`
  - Produces `HelloKafka` to topic `test`.
- **GET** `/api/producer/test?message=HelloKafka`
  - Test endpoint (does not produce to Kafka).

---

## 3. Build and Run Consumer

```
cd ../consumer
mvn clean package
java -jar target/consumer-0.0.1-SNAPSHOT.jar
```

The consumer will log messages received from the `test` topic.

---

## 4. Customization
- Change Kafka settings in `application.properties` in each project.
- Change topic name as needed.

---

## 5. Troubleshooting
- Ensure Kafka is running and accessible at `localhost:9092`.
- Check logs for errors if messages are not produced/consumed.

---

## 6. Run Kafka with Docker (Quick Steps)

1. Make sure you have Docker installed and running.
2. In your project root, create a file named `docker-compose.yml` with the following content:

   ```yaml
   version: '3.8'
   services:
     zookeeper:
       image: confluentinc/cp-zookeeper:7.5.0
       environment:
         ZOOKEEPER_CLIENT_PORT: 2181
         ZOOKEEPER_TICK_TIME: 2000
       ports:
         - "2181:2181"

     kafka:
       image: confluentinc/cp-kafka:7.5.0
       depends_on:
         - zookeeper
       ports:
         - "9092:9092"
       environment:
         KAFKA_BROKER_ID: 1
         KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
         KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
         KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
   ```

3. Start Kafka and Zookeeper:
   ```sh
   docker-compose up -d
   ```

4. Kafka will be available at `localhost:9092` and Zookeeper at `localhost:2181`.

---

## License
MIT
