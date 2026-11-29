# Baozi Store — API REST

## Sobre o projeto

Projeto acadêmico desenvolvido para a disciplina de Desenvolvimento Web Back-End da UNINTER.

A API REST Baozi Store tem como objetivo gerenciar clientes, produtos e pedidos de uma loja de Baozi, utilizando Java, Spring Boot e banco de dados relacional H2 em memória.

## Tecnologias utilizadas

- Java 17
- Spring Boot 4.0.10
- Spring Data JPA
- Spring Web MVC
- Hibernate
- Banco de dados H2 em memória
- Maven
- Eclipse IDE
- Postman
- Git e GitHub

## Funcionalidades

### Cliente

- Cadastrar cliente.
- Listar clientes.
- Consultar cliente por ID.
- Excluir cliente.
- Tratar consultas de clientes inexistentes.
- Impedir a exclusão de clientes com pedidos vinculados.

### Produto

- Cadastrar produto.
- Listar produtos.
- Consultar produto por ID.
- Excluir produto.
- Tratar consultas de produtos inexistentes.
- Impedir a exclusão de produtos com pedidos vinculados.

### Pedido

- Registrar pedido.
- Listar pedidos.
- Consultar pedido por ID.
- Excluir pedido.
- Tratar consultas de pedidos inexistentes.

## Endpoints da API

| Método | Endpoint | Descrição |
| --- | --- | --- |
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| DELETE | /clientes/{id} | Excluir cliente |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| DELETE | /produtos/{id} | Excluir produto |
| POST | /pedidos | Registrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| DELETE | /pedidos/{id} | Excluir pedido |

## Códigos de resposta HTTP

| Código | Descrição |
| --- | --- |
| 200 OK | Consulta realizada com sucesso |
| 201 Created | Registro cadastrado com sucesso |
| 204 No Content | Registro excluído com sucesso |
| 404 Not Found | Registro não encontrado |
| 409 Conflict | Exclusão impedida por existência de pedidos vinculados |

## Estrutura do projeto

O projeto está organizado em três camadas principais:

- Controller: gerenciamento das requisições HTTP.
- Model: representação das entidades Cliente, Produto e Pedido.
- Repository: acesso e persistência dos dados por meio do Spring Data JPA.

## Como executar o projeto

1. Clonar este repositório.
2. Importar o projeto como um projeto Maven na IDE.
3. Utilizar o Java 17.
4. Aguardar o carregamento das dependências Maven.
5. Executar a classe BaozistoreApplication.
6. Realizar as requisições utilizando o Postman.

A API estará disponível em:

http://localhost:8080

## Banco de dados

O projeto utiliza o banco de dados H2 em memória, configurado no arquivo application.properties.

Os dados são temporários e não permanecem armazenados após o encerramento da aplicação.

## Testes realizados

Os testes foram realizados utilizando o Postman, contemplando:

- 3 operações de cadastro.
- 6 operações de consulta.
- 3 operações de exclusão.
- 3 consultas de registros inexistentes (HTTP 404).
- 2 tentativas de exclusão de registros com pedidos vinculados (HTTP 409).

Total: 17 cenários de teste.

## Autoria

Desenvolvido por Jaquelina Batista de souza Goulart

UNINTER — Desenvolvimento Web Back-End — 2026.

Projeto desenvolvido para fins acadêmicos.
