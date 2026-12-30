# Telecom Network Monitor

A small system that monitors a simulated base station in real time, combining radio engineering with Java backend development.

## Features
- REST API for base stations and measurements
- Simulator that produces RSSI, SINR and temperature every 5 seconds
- Live dashboard with charts and on-screen warnings

## Tech stack
Java 21, Spring Boot, Spring Data JPA, H2

## Run
```bash
mvn spring-boot:run
```

Create a station:

```bash
curl -X POST localhost:8080/api/stations -H "Content-Type: application/json" -d '{"name":"BTS-1","latitude":40.59,"longitude":49.67,"frequencyMhz":1800}'
```

Then open http://localhost:8080

## Roadmap
- Alarm system
- Kafka and PostgreSQL
- Radio propagation models
