# 👤 Cliente API

API REST desenvolvida com **Java 17 + Spring Boot**, voltada para o gerenciamento de clientes. A aplicação permite cadastrar, listar, atualizar e excluir clientes, com dados armazenados em memória — ideal para estudos, testes e prototipagem rápida.

---

## 📊 Visão geral

- **Projeto:** Cliente API  
- **Objetivo:** CRUD completo de clientes  
- **Arquitetura:** REST com camadas Controller → Service → Repository  
- **Persistência:** Dados em memória (sem banco de dados)  
- **Status:** Projeto em desenvolvimento

---

## 🚀 Tecnologias utilizadas

- Java 17  
- Spring Boot  
- Maven  
- Docker (opcional)

---

## 🔐 Funcionalidades

- ➕ Cadastro de cliente  
- 📄 Listagem de todos os clientes  
- 🔍 Consulta por ID  
- ✏️ Atualização de dados  
- ❌ Exclusão de cliente  
- ✅ Validação de campos obrigatórios  
- ⚠️ Respostas padronizadas de erro

---

## 📦 Requisitos

- Java 17  
- Maven 3.8+  
- Docker (opcional)

---

## ▶️ Como executar

```bash
# Clonar o repositório
git clone https://github.com/RafaelEliasIoppi/cliente-api.git
cd cliente-api

# Build do projeto
mvn clean package -DskipTests

# Rodar a aplicação
mvn spring-boot:run
# ou
java -jar target/cliente-api.jar
