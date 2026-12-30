# Capstone 3 · Backend

REST API for the video game store, built with Spring Boot, Spring Data JPA, and MySQL. The Java source is in [`src/main/java/org/yearup`](src/main/java/org/yearup).

## Capstone 3 documentation

- [E-commerce project requirements](docs/capstone-3/project-requirements.pdf)
- [Running the website](docs/capstone-3/running-the-website.pdf)
- [Testing with Insomnia](docs/capstone-3/testing-with-insomnia.pdf)

## Database schema

The MySQL schema stores the product catalog, user accounts and profiles, shopping cart items, and orders. Each product belongs to a category. A cart can contain only one row per user and product pair, with the quantity stored on that row.

[![Video game store database diagram showing tables and foreign-key relationships](docs/capstone-3/database-schema.png)](docs/capstone-3/database-schema.png)

[View the database diagram at full size](docs/capstone-3/database-schema.png)

## UML class diagram

The diagram shows the controllers, services, repositories, and entities involved in the product catalog, sign-in, and registration.

![Backend UML class diagram](docs/diagramas/capstone-3-backend-uml.svg)

[Open the interactive diagram](docs/diagramas/capstone-3-backend-uml.html)

## Future Implementation
- Order history
- Inventory management
- Payment integration
- Reviews and rating
- Whishlist

## AI assistance 

- OpenAI image editing enhanced the readability of the existing database schema image.

- An AI assistant helped explain how to use `ResponseEntity` to return HTTP 201 Created when a category is added. This use is recorded in the source comment in [CategoriesController.java](src/main/java/org/yearup/controllers/CategoriesController.java#L72).
- OpenAI ChatGPT helped organize the reference PDFs, draft this README, and review the Java implementation. The review flagged the missing-category response, the featured-only product search, and the missing stock update.

