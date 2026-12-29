# Capstone 3 · Backend

REST API for the video game store, built with Spring Boot, Spring Data JPA, and MySQL. The Java source is in [`src/main/java/org/yearup`](src/main/java/org/yearup).

## Capstone 3 documentation

- [E-commerce project requirements](docs/capstone-3/enunciado.pdf)
- [Running the website](docs/capstone-3/ejecutar-sitio-web.pdf)
- [Testing with Insomnia](docs/capstone-3/pruebas-con-insomnia.pdf)

## UML class diagram

The diagram shows the controllers, services, repositories, and entities involved in the product catalog, sign-in, and registration.

![Backend UML class diagram](docs/diagramas/capstone-3-backend-uml.svg)

[Open the interactive diagram](docs/diagramas/capstone-3-backend-uml.html)

## AI assistance

- An AI assistant helped explain how to use `ResponseEntity` to return HTTP 201 Created when a category is added. This use is recorded in the source comment in [CategoriesController.java](src/main/java/org/yearup/controllers/CategoriesController.java#L72).
- OpenAI ChatGPT helped organize the reference PDFs, draft this README, and review the Java implementation. The review flagged the missing-category response, the featured-only product search, and the missing stock update.

