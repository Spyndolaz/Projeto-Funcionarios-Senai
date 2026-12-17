# Cadastro de Funcionários

API REST de cadastro de funcionários (CRUD) desenvolvida em **Java + Spring Boot** durante o curso técnico do SENAI. O código da aplicação fica na pasta [`funcionario/`](funcionario/).

## Stack

Java · Spring Boot 3.5 · Spring Data JPA · PostgreSQL · Bean Validation · Maven

## Como rodar

1. Crie o banco `Funcionarios` em um PostgreSQL local na porta `5432`.
2. Ajuste usuário e senha em `funcionario/src/main/resources/application.properties`.
3. Execute:

```bash
cd funcionario
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Status

Projeto de curso, arquivado para consulta.
