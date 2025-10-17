# ticketing-demo (PoC)

Basic PoC koji demonstrira:
- Spring Boot REST + Swagger
- Kafka producer/consumer
- Keycloak (JWT Resource Server)
- ELK logging (Logstash -> Elasticsearch -> Kibana)
- Actuator (health, metrics, info)
- Dockerfile + Helm chart

## 1) Pokretanje lokalnih servisa
```bash
cd ticketing-demo
docker compose up -d
```

Servisi:
- Kafka: localhost:9092
- Keycloak: http://localhost:8081 (admin/admin)
- Elasticsearch: http://localhost:9200
- Kibana: http://localhost:5601
- Logstash TCP: localhost:5000

Keycloak se diže s realmom **demo-realm**, klijentom **ticketing-demo-client** i korisnikom:
- username: `testuser`
- password: `testpass`

## 2) Pokretanje aplikacije
```bash
mvn spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui.html  
Actuator: http://localhost:8080/actuator/health

## 3) Dobivanje JWT tokena
```bash
TOKEN=$(curl -s -X POST "http://localhost:8081/realms/demo-realm/protocol/openid-connect/token"   -H "Content-Type: application/x-www-form-urlencoded"   -d "client_id=ticketing-demo-client"   -d "grant_type=password" -d "username=testuser" -d "password=testpass")
```

## 4) Pozivanje API-ja
```bash
# List
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/v1/tickets

# Create (producira Kafka event)
curl -X POST -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/v1/tickets

# Cancel (producira Kafka event)
curl -X POST -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/v1/tickets/{id}/cancel
```

## 5) Pregled logova u Kibani
- Otvori http://localhost:5601
- Kreiraj index pattern: `ticketing-demo-*`
- Vizualiziraj logove i brojač poziva

## 6) Docker image
```bash
docker build -t ticketing-demo:latest .
docker run -p 8080:8080 ticketing-demo:latest
```

## 7) Helm deploy (primjer)
```bash
helm install ticketing-demo ./helm/ticketing-demo
```