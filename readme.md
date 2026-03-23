# 📦 ACME Supply API

> API REST para el ciclo de abastecimiento de la compañía ACME. Transforma peticiones JSON a SOAP/XML y viceversa para integración con sistemas legacy.

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-green?style=for-the-badge&logo=springboot)
![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Docker](https://img.shields.io/badge/Docker-✅-blue?style=for-the-badge&logo=docker)
![License](https://img.shields.io/badge/License-Private-red?style=for-the-badge)

---

## 📋 Tabla de Contenidos

- [🏗️ Arquitectura](#-arquitectura)
- [🎯 Requisitos](#-requisitos)
- [⚡ Inicio Rápido](#-inicio-rápido)
- [🔧 Configuración](#-configuración)
- [📡 Endpoints API](#-endpoints-api)
- [🔄 Mapeo de Campos](#-mapeo-de-campos)
- [🧪 Testing](#-testing)
- [🐳 Docker](#-docker)
- [🔐 Seguridad](#-seguridad)
- [🐛 Troubleshooting](#-troubleshooting)
- [📄 Licencia](#-licencia)

---

## 🏗️ Arquitectura

│ CLIENTE (Tienda) │
│ JSON: POST /api/v1/pedidos/enviar │

│
▼

│ ACME API (Spring Boot) │

 │ 1. Controller: Recibe JSON 

 │ 2. Service: Orquesta la lógica de negocio

 │ 3. Transformer: JSON → XML (Request)

 │ 4. WebClient: Llama endpoint SOAP externo

 │ 5. Transformer: XML → JSON (Response)

 │ 6. Controller: Retorna JSON al cliente


│ ENDPOINT EXTERNO (Mocky.io)

│ SOAP/XML Response │
## Requisitos
🔹 Prerrequisitos del Sistema
Componente
Versión Mínima
Comando de Verificación
Java JDK
17+
java -version
Maven
3.8+
mvn -v
Docker
20.10+
docker --version
Docker Compose
2.0+
docker compose version
Git
2.30+
git --version

Dependencias del Proyecto
- spring-boot-starter-web
- spring-boot-starter-webflux
- jackson-dataformat-xml
- springdoc-openapi-starter-webmvc-ui
- lombok

## Inicio Rápido
# 1. Clonar el repositorio
git clone https://github.com/tu-usuario/acme-supply-api.git
cd acme-supply-api

# 2. Compilar el proyecto
./mvnw clean package -DskipTests

# 3. Ejecutar la aplicación
java -jar target/acme-supply-api-1.0.0.jar

# 4. Verificar que esté corriendo
curl http://localhost:8080/api/v1/pedidos/health
# Respuesta: "ACME Supply API is running"

Ejecución con Docker (Recomendado)
# 1. Construir y levantar contenedores
docker compose up -d --build

# 2. Verificar estado del contenedor
docker compose ps

# 3. Ver logs en tiempo real
docker compose logs -f acme-supply-api

# 4. Probar el endpoint
curl -X POST http://localhost:8080/api/v1/pedidos/enviar \
-H "Content-Type: application/json" \
-d @src/test/resources/sample-request.json

# 5. Detener servicios
docker compose down

Endpoints API
Enviar Pedido
http
POST /api/v1/pedidos/enviar
Content-Type: application/json
Accept: application/json

Request Body
{
"numPedido": "75630275",
"cantidadPedido": "1",
"codigoEAN": "00110000765191002104587",
"nombreProducto": "Armario INVAL",
"numDocumento": "1113987400",
"direccion": "CR 72B 45 12 APT 301"
}

Response Exitoso (200 OK)
{
"codigoEnvio": "80375472",
"estado": "Entregado exitosamente al cliente"
}

Response de Error (500 Internal Server Error)
{
"timestamp": "2024-01-15T10:30:45.123+00:00",
"status": 500,
"error": "Internal Server Error",
"message": "Error comunicándose con el endpoint externo",
"path": "/api/v1/pedidos/enviar"
}
Health Check
http GET /api/v1/pedidos/health
Response (200 OK)
ACME  API is running

Mapeo de Campos

Campo JSON
Campo XML
Tipo
Requerido
Ejemplo
numPedido
pedido
String
✅ Sí
"75630275"
cantidadPedido
Cantidad
String
✅ Sí
"1"
codigoEAN
EAN
String
✅ Sí
"00110000765191002104587"
nombreProducto
Producto
String
✅ Sí
"Armario INVAL"
numDocumento
Cedula
String
✅ Sí
"1113987400"
direccion
Direccion
String
✅ Sí
"CR 72B 45 12 APT 301"
Response: XML (SOAP) → JSON
Campo XML
Campo JSON
Tipo
Descripción
Ejemplo
Codigo
codigoEnvio
String
ID único del envío
"80375472"
Mensaje
estado
String
Estado de la entrega
"Entregado exitosamente"

Datos de Prueba
// Request de ejemplo
{
"numPedido": "75630275",
"cantidadPedido": "1",
"codigoEAN": "00110000765191002104587",
"nombreProducto": "Armario INVAL",
"numDocumento": "1113987400",
"direccion": "CR 72B 45 12 APT 301"
}

// Response esperado
{
"codigoEnvio": "80375472",
"estado": "Entregado exitosamente al cliente"
}

Testing
Ejecutar Tests
# Ejecutar todos los tests
./mvnw test

# Ejecutar con reporte de cobertura
./mvnw test jacoco:report

# Ejecutar test específico
./mvnw test -Dtest=PedidoControllerTest

# Ejecutar tests de integración
./mvnw verify -Pintegration

Cobertura de Código
Después de ejecutar jacoco:report, abre el reporte en:
📁 target/site/jacoco/index.html

🧩 Estructura de Tests
src/test/
├── java/com/acme/supply/
│   ├── controller/
│   │   └── PedidoControllerTest.java    # Tests del controller
│   ├── service/
│   │   ├── PedidoServiceTest.java       # Tests del servicio
│   │   └── SoapClientServiceTest.java   # Tests del cliente SOAP
│   ├── transformer/
│   │   ├── JsonToXmlTransformerTest.java
│   │   └── XmlToJsonTransformerTest.java
│   └── integration/
│       └── PedidoIntegrationTest.java   # Tests de integración
└── resources/
├── application-test.yml             # Configuración de tests
└── fixtures/
├── sample-request.json
└── sample-response.xml

Ejemplo de Test

@Test
void enviarPedido_DeberiaRetornarRespuestaExitosa() {
// Given
PedidoRequest request = PedidoRequest.builder()
.numPedido("75630275")
.cantidadPedido("1")
.codigoEAN("00110000765191002104587")
.nombreProducto("Armario INVAL")
.numDocumento("1113987400")
.direccion("CR 72B 45 12 APT 301")
.build();

    // When
    Mono<PedidoResponse> response = pedidoService.procesarPedido(request);
    
    // Then
    StepVerifier.create(response)
        .expectNextMatches(r -> 
            r.getCodigoEnvio() != null && 
            r.getEstado() != null)
        .verifyComplete();
}

Docker

Dockerfile
# Build stage
FROM eclipse-temurin:17-jre-alpine AS builder
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=10s --retries=3 \
CMD wget --no-verbose --tries=1 --spider http://localhost:8080/api/v1/pedidos/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]

docker-compose.yml
version: '3.8'

services:
acme-supply-api:
build: .
container_name: acme-supply-api
ports:
- "8080:8080"
environment:
- SPRING_PROFILES_ACTIVE=${SPRING_PROFILES_ACTIVE:-prod}
- EXTERNAL_SOAP_ENDPOINT=${EXTERNAL_SOAP_ENDPOINT}
healthcheck:
test: ["CMD", "wget", "--no-verbose", "--tries=1", "--spider", "http://localhost:8080/api/v1/pedidos/health"]
      interval: 30s
timeout: 10s
retries: 3
start_period: 40s
networks:
- acme-network
restart: unless-stopped

networks:
acme-network:
driver: bridge