# 📝 To-Do List API

API REST para gerenciamento de tarefas desenvolvida com Spring Boot.

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.x**
- **Spring Data JPA**
- **MySQL**
- **Gradle**
- **Lombok**
- **Bean Validation**

## 📋 Funcionalidades

- ✅ Criar nova tarefa
- ✅ Listar todas as tarefas
- ✅ Buscar tarefa por ID
- ✅ Filtrar tarefas por status (concluídas/pendentes)
- ✅ Buscar tarefas por título
- ✅ Atualizar tarefa
- ✅ Alternar status da tarefa (concluída/pendente)
- ✅ Deletar tarefa
- ✅ Validação de dados
- ✅ Tratamento global de exceções

## 🏗️ Arquitetura

O projeto segue o padrão de arquitetura em camadas:

```
├── controller/     # Endpoints da API
├── service/        # Regras de negócio
├── repository/     # Acesso ao banco de dados
├── model/          # Entidades JPA
├── dto/            # Objetos de transferência de dados
└── exception/      # Tratamento de exceções
```

## 🔧 Pré-requisitos

- Java 17 ou superior
- MySQL 8.0 ou superior
- Gradle 8.0+

## ⚙️ Configuração

1. Clone o repositório:
```bash
git clone https://github.com/mucidaa/todolist-api.git
cd todolist-api
```

2. Crie o banco de dados no MySQL:
```sql
CREATE DATABASE todolist_db;
```

3. Configure as credenciais do banco em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todolist_db?createDatabaseIfNotExist=true
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

4. Execute o projeto:
```bash
./gradlew bootRun
```

Ou no Windows:
```bash
gradlew.bat bootRun
```

A API estará disponível em: `http://localhost:8080`

## 📌 Endpoints

### Tarefas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/tasks` | Lista todas as tarefas |
| GET | `/api/tasks/{id}` | Busca tarefa por ID |
| GET | `/api/tasks/status/{completed}` | Filtra por status (true/false) |
| GET | `/api/tasks/search?title={texto}` | Busca por título |
| POST | `/api/tasks` | Cria nova tarefa |
| PUT | `/api/tasks/{id}` | Atualiza tarefa |
| PATCH | `/api/tasks/{id}/toggle` | Alterna status |
| DELETE | `/api/tasks/{id}` | Remove tarefa |

## 📦 Exemplo de Requisição

### Criar Tarefa (POST /api/tasks)

**Request Body:**
```json
{
  "title": "Estudar Spring Boot",
  "description": "Aprender sobre APIs REST",
  "completed": false
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "title": "Estudar Spring Boot",
  "description": "Aprender sobre APIs REST",
  "completed": false,
  "createdAt": "2024-11-12T20:30:00",
  "updatedAt": "2024-11-12T20:30:00"
}
```

## ✅ Validações

- Título: obrigatório, entre 3 e 100 caracteres
- Descrição: máximo 500 caracteres
- Status: boolean (completed)

## 🛠️ Tratamento de Erros

A API retorna respostas padronizadas para erros:

**404 Not Found:**
```json
{
  "timestamp": "2024-11-12T20:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Tarefa não encontrada com ID: 1"
}
```

**400 Bad Request (Validação):**
```json
{
  "timestamp": "2024-11-12T20:30:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "title": "O título é obrigatório"
  }
}
```

## 👨‍💻 Autor

**Alvaro Mucida**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/amucida/)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:alvaromucidaac@gmail.com)

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!