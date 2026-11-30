# Baozi Store API

API REST desenvolvida em Java 17 com Spring Boot para o trabalho de Desenvolvimento Web Back-End.

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- H2 Database
- Maven
- Postman

## Como executar

```powershell
java -version
mvn spring-boot:run
```

Se o Maven Wrapper não estiver disponível no ambiente, use Maven instalado ou o Maven configurado no IDE.

A API estará disponível em `http://localhost:8080`.

## Endpoints

| Entidade | POST | GET geral | GET por ID | PUT por ID | DELETE por ID |
|---|---|---|---|---|---|
| Cliente | POST /clientes | GET /clientes | GET /clientes/{id} | PUT /clientes/{id} | DELETE /clientes/{id} |
| Produto | POST /produtos | GET /produtos | GET /produtos/{id} | PUT /produtos/{id} | DELETE /produtos/{id} |
| Pedido | POST /pedidos | GET /pedidos | GET /pedidos/{id} | PUT /pedidos/{id} | DELETE /pedidos/{id} |

## Dados do estudo de caso

- Cliente: Jeferson Braine Leal - 2147463
- Produto: Baozi de Porco
- Preço: R$ 8,50
- Quantidade solicitada: 12 unidades
