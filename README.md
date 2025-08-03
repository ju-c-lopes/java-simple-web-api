

Este projeto é uma API REST desenvolvida com Spring Boot para gerenciar usuários. Ele utiliza o Springdoc OpenAPI para documentação automática dos endpoints.

## Funcionalidades
- Cadastro de usuários
- Listagem de usuários
- Manipulação de exceções personalizadas
- Documentação interativa via Swagger UI

## Tecnologias Utilizadas
- Java
- Spring Boot
- Spring Data JPA
- Springdoc OpenAPI
- H2 Database (para testes)

## Como executar
1. Certifique-se de ter o Java 17+ instalado.
2. Execute o comando abaixo na raiz do projeto:
   ```
   ./mvnw spring-boot:run
   ```
3. Acesse a documentação da API em:
   [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

![Swagger UI Screenshot](swagger.png)

## Estrutura do Projeto
- `controller/`: Endpoints da API
- `model/`: Entidades do sistema
- `repository/`: Repositórios JPA
- `handler/`: Manipulação de exceções
- `doc/`: Configuração do Swagger/OpenAPI

