# Cadastro de Usuários

Projeto de estudos desenvolvido com Java e Spring Boot, com o objetivo de praticar a criação de uma API REST e a organização de aplicações back-end.

## Objetivo do Projeto

Este projeto tem como finalidade consolidar conhecimentos em:
- Desenvolvimento de API REST com Spring Boot
- Organização do código em camadas (Controller, Service, Repository, Model)
- Uso de métodos HTTP (GET, POST, DELETE)
- Persistência de dados com Spring Data JPA
- Boas práticas iniciais de desenvolvimento back-end

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- Lombok

## Estrutura do Projeto




## Endpoints da API

### Criar usuário
- **POST** `/usuarios`
- Corpo da requisição (JSON):
```json
{
  "nome": "Exemplo",
  "idade": "11"
}

Listar usuários

GET /usuarios

Deletar usuário

DELETE /usuarios/{id}

Como Executar o Projeto
Pré-requisitos

Java JDK instalado

Maven instalado

IDE de sua preferência



## Estrutura do Projeto


src/main/java/com/david/CadastroDeUsuarios
├── controller
│   └── UsuarioController.java
├── model
│   └── UsuarioModel.java
├── repository
│   └── UsuarioRepository.java
├── service
│   └── UsuarioService.java
└── CadastroDeUsuariosApplication.java
