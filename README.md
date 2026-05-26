# Place API

API REST CRUD de gerenciamento de lugares desenvolvida com Spring Boot.

## 🚀 Funcionalidades

- Criar lugares
- Listar lugares
- Buscar lugar por ID
- Atualizar lugares
- Deletar lugares
- Buscar lugares por nome
- Geração automática de slug
- Validação de dados com Bean Validation

---

## 🛠 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Lombok
- Bean Validation
- Maven
- Banco de dados H2/MySQL

---

## 📁 Estrutura do projeto

```plaintext
src/main/java
│
├── controller
├── dto
├── model
├── repository
└── service
```

---

## 📌 Endpoints

### Criar lugar

```http
POST /places
```

### Listar todos os lugares

```http
GET /places
```

### Buscar lugar por ID

```http
GET /places/{id}
```

### Buscar por nome

```http
GET /places?name=praia
```

### Atualizar lugar

```http
PUT /places/{id}
```

### Deletar lugar

```http
DELETE /places/{id}
```

---

## 📥 Exemplo de requisição

```json
{
  "name": "Praia Grande",
  "city": "Santos",
  "state": "SP"
}
```

---

## 📤 Exemplo de resposta

```json
{
  "id": 1,
  "name": "Praia Grande",
  "slug": "praia-grande",
  "city": "Santos",
  "state": "SP",
  "createdAt": "2026-05-26T12:00:00",
  "updatedAt": "2026-05-26T12:00:00"
}
```

---

## ▶️ Como executar o projeto

### Clone o repositório

```bash
git clone URL_DO_REPOSITORIO
```

### Entre na pasta do projeto

```bash
cd place-api
```

### Execute o projeto

```bash
./mvnw spring-boot:run
```

---

## 🧪 Testes da API

Você pode testar os endpoints utilizando:

- Postman
- Insomnia

---

## 📚 Conceitos aplicados

- Arquitetura em camadas
- DTOs
- CRUD REST
- Injeção de dependência
- JPA/Hibernate
- Validação de dados
- Boas práticas em APIs REST

---