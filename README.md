# Mostruário de Perfumes

API REST para o mostruário de perfumes de uma barbearia. A ideia é que o barbeiro cadastre e atualize os perfumes à venda, e os clientes consultem a vitrine pelo celular.

> Projeto em desenvolvimento.

## Tecnologias

- Java 21
- Spring Boot 4 (Web, Data JPA, Validation)
- Maven
- H2 (banco em memória, para desenvolvimento)

## Como rodar

Na pasta do projeto:

```
.\mvnw.cmd spring-boot:run
```

A porta da API está definida em `src/main/resources/application.properties`.

## Status

- [x] Entidade `Perfumes`
- [x] `PerfumesRepository`
- [ ] Controller com CRUD
- [ ] Validações e tratamento de erros
- [ ] Migração para PostgreSQL
- [ ] Autenticação do admin
- [ ] Upload de fotos
