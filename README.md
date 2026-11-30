# Baozi Store

API REST para clientes, produtos e pedidos de uma loja fictícia de pão chinês.

Trabalho da disciplina Desenvolvimento Web Back-End (UNINTER, 2026).  
Package: `br.com.lenamoromisato.baozistore`

## Objetivo

API em Java e Spring Boot com entidades JPA, MySQL, JSON, MVC do Spring e testes no Postman.

## Tecnologias

| Tecnologia                  | Função                 |
| --------------------------- | ---------------------- |
| Java 21                     | Linguagem              |
| Spring Boot 4.2             | Estrutura da aplicação |
| Spring Web                  | API REST               |
| Spring Data JPA / Hibernate | Persistência           |
| Jakarta Validation          | Validação de entrada   |
| MySQL                       | Banco de dados         |
| Maven Wrapper               | Build e execução       |
| Postman                     | Testes                 |

## Pré-requisitos

- JDK 21
- MySQL em execução
- Banco `baozistore` criado
- Postman (opcional)

Não precisa instalar Maven globalmente: o projeto já traz o Wrapper (`mvnw` / `mvnw.cmd`).

## Configuração

Crie o banco:

```sql
CREATE DATABASE baozistore;
```

Em `src/main/resources/application.properties`:

```properties
spring.application.name=baozistore

spring.datasource.url=jdbc:mysql://localhost:3306/baozistore
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
server.error.include-stacktrace=never
server.error.include-message=always
```

Se o MySQL estiver em outro host ou porta, ajuste a URL JDBC.  
Não versionar senha real no repositório.

## Execução

Na raiz do projeto:

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

Outros comandos:

```bash
.\mvnw.cmd compile
.\mvnw.cmd test
.\mvnw.cmd clean package
```

## Arquitetura

```text
Postman → Controller → Service → Repository → MySQL
```

| Package      | Responsabilidade               |
| ------------ | ------------------------------ |
| `model`      | Entidades JPA                  |
| `repository` | Acesso a dados                 |
| `service`    | Regras de negócio              |
| `controller` | Endpoints HTTP                 |
| `dto`        | Entrada para criação de pedido |

## Modelo de dados

### Customer

| Campo           | Tipo      | Descrição        |
| --------------- | --------- | ---------------- |
| `id`            | Long      | Chave primária   |
| `name`          | String    | Nome             |
| `customerSince` | LocalDate | Data de cadastro |

### Product

| Campo     | Tipo       | Descrição       |
| --------- | ---------- | --------------- |
| `id`      | Long       | Chave primária  |
| `name`    | String     | Nome            |
| `price`   | BigDecimal | Preço unitário  |
| `inStock` | Boolean    | Disponibilidade |

### Order

| Campo      | Tipo     | Descrição               |
| ---------- | -------- | ----------------------- |
| `id`       | Long     | Chave primária          |
| `customer` | Customer | Cliente (`customer_id`) |
| `product`  | Product  | Produto (`product_id`)  |
| `quantity` | Integer  | Quantidade              |

Cada pedido tem um cliente, um produto e uma quantidade.  
O POST de pedido usa o DTO `CreateOrderDto` (`customerId`, `productId`, `quantity`).

## Endpoints

Base: `http://localhost:8080`

| Método | Caminho           | Descrição         | Status |
| ------ | ----------------- | ----------------- | ------ |
| POST   | `/customers`      | Cadastrar cliente | 201    |
| GET    | `/customers`      | Listar clientes   | 200    |
| GET    | `/customers/{id}` | Consultar cliente | 200    |
| PUT    | `/customers/{id}` | Atualizar cliente | 200    |
| DELETE | `/customers/{id}` | Excluir cliente   | 204    |
| POST   | `/products`       | Cadastrar produto | 201    |
| GET    | `/products`       | Listar produtos   | 200    |
| GET    | `/products/{id}`  | Consultar produto | 200    |
| PUT    | `/products/{id}`  | Atualizar produto | 200    |
| DELETE | `/products/{id}`  | Excluir produto   | 204    |
| POST   | `/orders`         | Registrar pedido  | 201    |
| GET    | `/orders`         | Listar pedidos    | 200    |
| GET    | `/orders/{id}`    | Consultar pedido  | 200    |
| PUT    | `/orders/{id}`    | Atualizar pedido  | 200    |
| DELETE | `/orders/{id}`    | Excluir pedido    | 204    |

Erros comuns: `400` (dados inválidos), `404` (não encontrado), `409` (cliente ou produto com pedido vinculado).

## Exemplos de body

### POST `/customers`

```json
{
  "name": "NomeDoUsuario",
  "customerSince": "2026-11-26"
}
```

### POST `/products`

```json
{
  "name": "Bao Tradicional",
  "price": 8.5,
  "inStock": true
}
```

### POST `/orders`

```json
{
  "customerId": 1,
  "productId": 1,
  "quantity": 3
}
```

Sugestão de teste: criar cliente e produto, criar o pedido, consultar e só depois excluir (pedido, produto, cliente).

## Autor

Lena Moromisato · UNINTER
