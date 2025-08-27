# Day 2

## Setup

1. Start Kafka locally (Docker or direct install). Example using Docker Compose:
   ```yaml
   docker-compose up -d
   ```

2. Create a topic: (if using kafka without the provided docker-compose.yml)
   ```bash
   kafka-topics.sh --create --topic demo-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
   ```

3. Run producer:
   ```bash
   mvn compile exec:java -Dmain.class=com.example.KafkaProducerApp
   ```

4. Run consumer:
   ```bash
   mvn compile exec:java -Dmain.class=com.example.KafkaConsumerApp
   ```
