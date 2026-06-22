# 🚀 Order Service: Arquitectura Basada en Eventos

Este proyecto es un microservicio de pedidos construido con **Quarkus**, diseñado para manejar alta concurrencia mediante mensajería asíncrona con **Apache Kafka**.

## 🏗️ Arquitectura del Sistema

El sistema utiliza un patrón de diseño orientado a eventos para desacoplar el procesamiento de pedidos de su creación, garantizando resiliencia y escalabilidad.

### Flujo de Datos (Contenedores)

El sistema está compuesto por componentes desacoplados que permiten que el servicio de pedidos opere de forma independiente al procesamiento posterior.

## 🛠️ Stack Tecnológico

- **Java 21**
- **Quarkus 3.36.3**: Framework optimizado para Kubernetes y despliegues nativos.
- **Apache Kafka**: Bus de eventos para la comunicación asíncrona entre servicios.
- **PostgreSQL**: Base de datos relacional para persistencia de pedidos.
- **Hibernate Panache**: Simplificación de acceso a datos (ORM).

## 🚀 Cómo ejecutar localmente

1. Asegúrate de tener **Docker** instalado y corriendo (Quarkus levantará automáticamente PostgreSQL y Kafka mediante *DevServices*).
2. Clona este repositorio:

```bash
git clone <tu-url-del-repositorio>
```

3. Ejecuta el entorno de desarrollo:

```bash
mvn clean quarkus:dev
```

La API estará disponible en:

```text
http://localhost:8081/orders
```

## 🧪 Cómo probar el flujo

Envía un pedido mediante POST a `http://localhost:8081/orders` con el siguiente JSON:

```json
{
  "product": "Laptop apple",
  "customerName": "karen",
  "price": 1500.00
}
```

Observa en la terminal cómo el servicio procesa el pedido, envía un evento a Kafka y el consumidor lo recibe y registra el log de éxito automáticamente.

## 🧠 Desafíos Técnicos Resueltos

### Desacoplamiento
Implementación de Kafka para asegurar que los pedidos se procesen incluso si otros servicios (como facturación o envío) están temporalmente fuera de línea.

### Validación de Datos
Uso de `jakarta.validation` para garantizar la integridad de los datos en la base de datos.

### Serialización Automatizada
Configuración del bus de eventos para manejar la conversión de objetos Java a JSON mediante la generación de código nativa de Quarkus.

---

Desarrollado como parte de la transición hacia Software Development Engineering.
izada: Configuración del bus de eventos para manejar la conversión de objetos Java a JSON sin configuración compleja.