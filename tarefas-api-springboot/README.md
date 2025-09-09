# Tarefas API (Spring Boot + MySQL)

API RESTful simples para gerenciamento de tarefas.

## Endpoints

- `POST /api/tarefas` — cria tarefa
- `GET /api/tarefas` — lista tarefas
- `GET /api/tarefas/{id}` — consulta por id
- `PUT /api/tarefas/{id}` — atualiza tarefa
- `DELETE /api/tarefas/{id}` — remove tarefa

## Requisitos
- Java 17+
- Maven 3.9+
- MySQL 8+

## Como rodar

1. Ajuste `src/main/resources/application.properties` com seu usuário/senha do MySQL.
2. Garanta que o MySQL esteja rodando e que você tenha permissão para criar o schema `tarefasdb`.
3. Build e execute:
   ```bash
   mvn spring-boot:run
   ```
4. Teste rapidamente:
   ```bash
   curl -X POST http://localhost:8080/api/tarefas -H "Content-Type: application/json" -d '{"nome":"Estudar Spring","dataEntrega":"2025-09-30","responsavel":"Alex"}'
   curl http://localhost:8080/api/tarefas
   ```

## Postman
Importe o arquivo `postman/Tarefas API.postman_collection.json`.
