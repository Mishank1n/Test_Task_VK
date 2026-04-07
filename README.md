# 🚀 Test_Task_VK

> Профильное тестовое задание для позиции **Java Developer** в ВКонтакте

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![gRPC](https://img.shields.io/badge/gRPC-1.63-000000?style=for-the-badge&logo=grpc&logoColor=white)](https://grpc.io/)
[![Tarantool](https://img.shields.io/badge/Tarantool-3.2-FFB800?style=for-the-badge&logo=linux&logoColor=white)](https://www.tarantool.io/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://docs.docker.com/compose/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

---

## 📋 О проекте

**Test_Task_VK** — это микросервисное приложение, разработанное как тестовое задание для позиции Java-разработчика. Проект демонстрирует навыки работы с современными технологиями распределённых систем:

- ✅ Высокопроизводительный обмен данными через **gRPC**
- ✅ Хранение данных в **Tarantool** (in-memory + persistent)
- ✅ Микросервисная архитектура с **Spring Cloud**

---

## 🏗️ Архитектура проекта
```text
📦 Test_Task_VK
 ┣ 📂 core/                    # Бизнес-логика и API
 ┃ ┣ 📂 grpc/                  # gRPC сервисы и клиенты
 ┃ ┣ 📂 proto-schemas/         # .proto файлы для генерации кода
 ┃ ┗ 📄 pom.xml                # Зависимости core-модуля
 ┣ 📂 infra/                   # Инфраструктурные сервисы
 ┃ ┣ 📂 config-server/         # Spring Cloud Config Server
 ┃ ┣ 📂 discovery-server/      # Service Discovery (Eureka)
 ┃ ┗ 📄 pom.xml                # Зависимости infra-модуля
 ┣ 📄 docker-compose.yaml      # Оркестрация контейнеров
 ┣ 📄 pom.xml                  # Корневой POM (управление версиями)
 ┗ 📄 README.md                # Этот файл
```
