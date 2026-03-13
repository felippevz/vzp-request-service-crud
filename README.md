# 🛒 Product Management API (CRUD)

API RESTful desenvolvida com [Request Service](https://github.com/felippevz/vzp-spring-crud) para o gerenciamento simplificado de produtos. O projeto demonstra a implementação de um CRUD completo em uma nova biblioteca.

---

## 🚀 Tecnologias Utilizadas

* **Java 25**
* **vzp-request-service** (mini-Framework de requisições HTTP)
* **Maven** (Gerenciador de dependências)
* **Postman** (Para testes de endpoints)

---

## 🛠️ Como executar o projeto

1. **Clone o repositório:**
````
git clone https://github.com/felippevz/vzp-spring-crud.git
````
    

2. **Entre na pasta do projeto:**
   `cd vzp-spring-crud`


3. **Execute a aplicação via terminal:**
   `./mvnw spring-boot:run`

> **Nota:** A API estará rodando por padrão em `http://localhost:8080`.

---

## 📡 Endpoints da API

Abaixo, os endpoints disponíveis para interação com o recurso de produtos:

| Método | Endpoint | Descrição | Status Sucesso |
| :--- | :--- | :--- | :--- |
| **GET** | `/products` | Retorna a lista de todos os produtos | `200 OK` |
| **GET** | `/products/{id}` | Busca um produto específico pelo ID | `200 OK` |
| **POST** | `/products` | Cria um novo produto | `201 Created` |
| **PUT** | `/products/{id}` | Atualiza os dados de um produto existente | `200 OK` |
| **DELETE** | `/products/{id}` | Remove um produto do sistema | `204 No Content` |

---

## 📦 Estrutura do Objeto (JSON)

Para as requisições de criação (**POST**) e atualização (**PUT**), utilize o seguinte formato no **Body** (raw/JSON) do Postman:

```json
{
  "name": "nome do produto",
  "description": "descrição do produto",
  "price": preço,
  "quantity": quantidade
}
