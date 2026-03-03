# Store Infrastructure ([axgiri.tech](https://axgiri.tech))

store_infrastructure is the shared runtime foundation of the platform. It provides messaging, cache, artifact hosting, and full observability components used by all business microservices.

## Status

Operational base layer for local and server environments. It standardizes how services communicate, publish telemetry, and are diagnosed.

### Role in the architecture

store_infrastructure is the operational backbone. It defines the common environment where services discover dependencies and where telemetry is collected, stored, and visualized.

This module keeps infrastructure concerns centralized and reproducible.

### Functional scope

- provides Kafka for asynchronous service communication
- provides Redis for in memory state and cache workloads
- provides Nexus for private dependency distribution
- provides Prometheus, Loki, Tempo, and Alloy for telemetry pipeline
- provides Grafana dashboards for metrics, logs, and traces
- provides utility tools such as PgAdmin and Elasticvue for diagnostics

### Runtime contract highlights

- Kafka provides asynchronous backbone for interservice events
- Redis provides fast state access for cache and transient data
- Nexus provides private artifact distribution for internal modules
- Prometheus, Loki, Tempo, and Alloy define the observability pipeline
- Grafana provides the unified operator view for metrics, logs, and traces

### Observability model

- metrics are scraped and retained in Prometheus
- logs are aggregated in Loki
- distributed traces are collected in Tempo
- Alloy acts as telemetry collector and forwarder across the stack

### Tech Stack

- Docker Compose orchestration
- Apache Kafka and kafka-exporter
- Redis
- Sonatype Nexus
- Prometheus
- Loki
- Tempo
- Grafana Alloy
- Grafana dashboards
- PgAdmin and Elasticvue for operations

### Platform impact

store_infrastructure ensures that auth, core, chat, gateway, and related services run in one consistent environment with shared operational visibility.

Without this layer, each microservice would require separate local setup and independent diagnostics, which would slow debugging and increase integration drift.

## All microservices

- https://github.com/axgiri/store-jwt-spring-boot-starter
- https://github.com/axgiri/store_gateway
- https://github.com/axgiri/store_infrastructure
- https://github.com/axgiri/store_auth
- https://github.com/axgiri/store_core
- https://github.com/axgiri/store_chat
- https://github.com/Scheldie/Notification_Reports