# DigitalPress Platform — Microservices

## Architecture

```
Client → API Gateway (8080)
              ├── user-service    (8081)  → H2
              ├── article-service (8082)  → H2 + Kafka Producer
              ├── comment-service (8083)  → H2
              └── notification-service (8084) → Kafka Consumer

Eureka Server (8761) — Service Discovery
Kafka + Zookeeper  — Messaging
```

## Lancer le projet

### Prérequis
- Java 17
- Maven
- Docker + Docker Compose

### 1. Build tous les services
```bash
mvn clean package -DskipTests
```

### 2. Lancer avec Docker Compose
```bash
docker-compose up --build
```

### 3. Vérifier que tout tourne
- Eureka Dashboard : http://localhost:8761
- API Gateway : http://localhost:8080

---

## Endpoints

### Auth (via Gateway)
```
POST http://localhost:8080/auth/register
{
  "username": "john",
  "email": "john@test.com",
  "password": "123456",
  "role": "JOURNALIST"
}

POST http://localhost:8080/auth/login
{
  "username": "john",
  "password": "123456"
}
→ Récupérer le token JWT
```

### Articles (nécessite token JWT)
```
Authorization: Bearer <token>

POST   /articles              → Créer un article
GET    /articles              → Lister (paginé)
GET    /articles/published    → Articles publiés
GET    /articles/{id}         → Un article
PUT    /articles/{id}         → Modifier
PATCH  /articles/{id}/publish → Publier (envoie event Kafka)
DELETE /articles/{id}         → Supprimer
GET    /articles/stats        → Statistiques
```

### Commentaires (nécessite token JWT)
```
POST   /comments                    → Ajouter un commentaire
GET    /comments/article/{id}       → Commentaires d'un article
PATCH  /comments/{id}/moderate?status=APPROVED|REJECTED → Modérer
DELETE /comments/{id}               → Supprimer
```

### Utilisateurs
```
GET /users/{id} → Infos d'un utilisateur
```

---

## Flux Kafka
Quand un article est publié (`PATCH /articles/{id}/publish`) :
1. Article Service publie sur le topic `article.published`
2. Notification Service consomme et logue la notification simulée

---

## H2 Console (dev)
- User Service    : http://localhost:8081/h2-console  (JDBC: `jdbc:h2:mem:userdb`)
- Article Service : http://localhost:8082/h2-console  (JDBC: `jdbc:h2:mem:articledb`)
- Comment Service : http://localhost:8083/h2-console  (JDBC: `jdbc:h2:mem:commentdb`)
