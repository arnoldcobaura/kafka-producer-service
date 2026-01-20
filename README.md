# Producer Service – Kafka Learning Example

Este proyecto es un **ejemplo educativo** para aprender cómo un microservicio
publica eventos en **Apache Kafka** usando **Spring Boot**.

---

## 🧩 Arquitectura

```
[ Client ]
    |
    v
[ Producer Service ] ---> Kafka ---> [ Consumer Service ]
```

Este servicio:

* expone una API REST
* publica eventos en Kafka
* no consume mensajes

---

## 🚀 Tecnologías

* Java 17
* Spring Boot
* Spring Web
* Spring for Apache Kafka
* Apache Kafka (Docker)

---

## 📦 Requisitos

* Java 17
* Docker

---

## 🐳 Levantar Kafka (Docker simple)

Para este ejemplo, Kafka se levanta **usando comandos Docker directos**,
sin `docker-compose`.

---

### ▶️ 1. Levantar Zookeeper

```bash
docker run -d \
  --name zookeeper \
  -p 2181:2181 \
  -e ZOOKEEPER_CLIENT_PORT=2181 \
  confluentinc/cp-zookeeper:7.6.0
```

---

### ▶️ 2. Levantar Kafka

```bash
docker run -d \
  --name kafka \
  -p 9092:9092 \
  -e KAFKA_BROKER_ID=1 \
  -e KAFKA_ZOOKEEPER_CONNECT=host.docker.internal:2181 \
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
  -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
  confluentinc/cp-kafka:7.6.0
```

---

### 🧪 Verificar contenedores

```bash
docker ps
```

Deberías ver:

* `zookeeper`
* `kafka`

---

## ▶️ Ejecutar el Producer Service

Desde la raíz del proyecto:

```bash
./mvnw spring-boot:run
```

El servicio inicia en:

```
http://localhost:8080
```

---

## 📡 Endpoint disponible

### Crear pedido (publica evento en Kafka)

```http
POST /orders
```

Ejemplo:

```bash
curl -X POST http://localhost:8080/orders
```

Respuesta:

```
Order event sent to Kafka
```

---

## 📤 Evento publicado

Topic: `orders`

```json
{
  "orderId": 1,
  "total": 99.90
}
```

---

## ⛔ Detener Kafka

```bash
docker stop kafka zookeeper
docker rm kafka zookeeper
```

---

## 🧠 Concepto clave

> REST inicia la acción
> Kafka desacopla sistemas
> Los consumidores procesan cuando pueden

---

## 🔜 Próximo paso

* Crear el **consumer-service**
* Escuchar el topic `orders`
* Apagar el consumer y ver cómo Kafka conserva los mensajes

Este proyecto está pensado para **entender Kafka**, no para producción.
