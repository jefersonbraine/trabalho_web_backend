# Baozi Store API

API REST desenvolvida em Java 17 com Spring Boot para o trabalho de Desenvolvimento Web Back-End.

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- H2 Database
- Maven
- Postman

## Requisitos

- JDK 17 ou superior. O projeto é compilado para Java 17.
- Maven instalado e disponível no `PATH`. Este projeto não inclui Maven Wrapper (`mvnw`).

Confira a instalação com:

```powershell
java -version
mvn -version
```

Se `mvn` não for reconhecido, instale o Maven ou adicione a pasta `bin` do Maven ao `PATH`.

## Como executar

Na pasta do projeto, onde está o arquivo `pom.xml`, execute:

```powershell
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

O banco H2 é mantido em memória; os dados são apagados quando a aplicação é encerrada ou reiniciada.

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

A coleção de requisições Postman está em `postman/Baozi-Store.postman_collection.json`.
