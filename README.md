# cadastro-de-produtos

API desenvolvida com **Java** e **Spring Boot** para cadastro e consulta de produtos, incluindo informações comerciais e imagens de miniatura.

## Funcionalidades

- Cadastro de produtos com imagem.
- Consulta de produto pelo identificador.
- Listagem de produtos cadastrados.
- Exclusão de produtos.
- Registro de informações como nome, descrição, marca, preço, categoria e estoque.

## Endpoint principal

O recurso utiliza a rota base `/produtos`. O cadastro recebe os dados do produto e a imagem em partes da requisição (`multipart/form-data`).

## Tecnologias

- Java
- Spring Boot
- Spring Data JPA
- Maven
- Upload de arquivos com MultipartFile

## Como executar

1. Abra a pasta `prjCadProdutos` em uma IDE compatível com projetos Maven.
2. Confira as configurações em `src/main/resources/application.properties`.
3. Execute a classe principal `PrjCadProdutosApplication`.

---
Projeto desenvolvido para praticar APIs REST, persistência de dados e upload de imagens.