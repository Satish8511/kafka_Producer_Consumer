# Kafka Consumer Application

A Spring Boot application that consumes messages from Apache Kafka topics.

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java 21** or higher
- **Maven 3.6+**
- **Apache Kafka** (running locally on port 9092)
- **Zookeeper** (required by Kafka)

## Project Structure

```
consumer/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/kafka/consumer/
│   │   │       ├── ConsumerApplication.java      # Main Spring Boot application
│   │   │       ├── KafkaConsumerService.java     # Kafka message consumer
│   │   │       └── ServletInitializer.java       # WAR deployment support (optional)
│   │   └── resources/
│   │       └── application.properties            # Configuration file
│   └── test/
│       └── java/
│           └── com/kafka/consumer/
│               └── ConsumerApplicationTests.java # Unit tests
├── pom.xml                                       # Maven configuration
└── README.md                                     # This file
```

## Getting Started

### 1. Start Apache Kafka

If you don't have Kafka running, follow these steps:

#### Using Docker (Recommended)

```bash
docker run -d --name zookeeper -p 2181:2181 confluentinc/cp-zookeeper:7.5.0 \
  -e ZOOKEEPER_CLIENT_PORT=2181
```

```bash
docker run -d --name kafka -p 9092:9092 \
  -e KAFKA_BROKER_ID=1 \
  -e KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181 \
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
  -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
  --link zookeeper \
  confluentinc/cp-kafka:7.5.0
```

#### Using Local Installation

1. Download Kafka from [https://kafka.apache.org/downloads](https://kafka.apache.org/downloads)
2. Extract the archive
3. Start Zookeeper:
   ```bash
   bin/zookeeper-server-start.sh config/zookeeper.properties
   ```
4. Start Kafka (in another terminal):
   ```bash
   bin/kafka-server-start.sh config/server.properties
   ```

### 2. Create a Kafka Topic

Create a topic named `test` that the consumer will listen to:

```bash
kafka-topics --create --topic test --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

### 3. Build the Application

Navigate to the project directory and build using Maven:

```bash
cd consumer
mvn clean install
```

### 4. Run the Application

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Or build and run the JAR file:

```bash
mvn clean package
java -jar target/consumer-0.0.1-SNAPSHOT.jar
```

You should see output similar to:
```
Starting ConsumerApplication v0.0.1-SNAPSHOT
The following 1 profile is active: "default"
...
Started ConsumerApplication in X.XXX seconds
```

## Configuration

The application is configured via `src/main/resources/application.properties`:

```properties
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=test-group
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.apache.kafka.common.serialization.StringDeserializer
```

### Configuration Options

| Property | Description | Default Value |
|----------|-------------|----------------|
| `spring.kafka.bootstrap-servers` | Kafka broker addresses | `localhost:9092` |
| `spring.kafka.consumer.group-id` | Consumer group ID | `test-group` |
| `spring.kafka.consumer.auto-offset-reset` | Offset reset behavior | `earliest` |
| `spring.kafka.consumer.key-deserializer` | Key deserializer class | `StringDeserializer` |
| `spring.kafka.consumer.value-deserializer` | Value deserializer class | `StringDeserializer` |

## Testing the Consumer

### Using Kafka Command Line Producer

In another terminal, produce messages to the `test` topic:

```bash
kafka-console-producer --topic test --bootstrap-server localhost:9092
```

Then type messages and press Enter. The consumer application will display received messages like:

```
Received message: Hello Kafka
Received message: This is a test message
```

## How It Works

### KafkaConsumerService

The `KafkaConsumerService` class is annotated with `@Service` and contains a method annotated with `@KafkaListener`:

```java
@KafkaListener(topics = "test", groupId = "test-group")
public void listen(String message) {
    System.out.println("Received message: " + message);
}
```

This method automatically:
- Listens to the `test` topic
- Belongs to the `test-group` consumer group
- Receives messages as strings
- Prints the received message to the console

## Technologies Used

- **Spring Boot 4.0.3** - Java framework for building applications
- **Spring Kafka** - Integration with Apache Kafka
- **Apache Kafka** - Distributed event streaming platform
- **Maven** - Build automation tool
- **Java 21** - Programming language

## Troubleshooting

### Connection Refused Error

```
Connection refused: localhost:9092
```

**Solution:** Ensure Kafka is running on port 9092. Check your Kafka configuration.

### Topic Does Not Exist

```
Topic test does not exist
```

**Solution:** Create the topic using the command provided in step 2.

### No Messages Received

**Solution:**
1. Verify the producer is sending messages to the correct topic: `test`
2. Check that the consumer application is running and has started successfully
3. Ensure Kafka is running and accessible

## Next Steps

### Enhance the Consumer

1. **Add Logging** - Replace `System.out.println()` with SLF4J/Logback
2. **Database Integration** - Store consumed messages in a database
3. **Error Handling** - Add exception handling and retry logic
4. **Multiple Topics** - Listen to multiple Kafka topics
5. **Message Serialization** - Handle complex JSON objects using Jackson

### Example: Consuming JSON Messages

```java
@KafkaListener(topics = "test", groupId = "test-group")
public void consumeJsonMessage(@Payload User user) {
    System.out.println("Received user: " + user);
}
```

## Additional Resources

- [Spring Kafka Documentation](https://spring.io/projects/spring-kafka)
- [Apache Kafka Documentation](https://kafka.apache.org/documentation/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)

## License

This project is part of a Spring Boot Kafka demo application.

## Support

For issues or questions, please refer to the official documentation or create an issue in the project repository.

