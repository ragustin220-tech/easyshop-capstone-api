# Capstone 3
This is my Capstone 3 project for Year Up. I took on the role of a backend developer joining an existing project: 
I implemented a missing feature, found and fixed two reported bugs, and wrote unit tests to prove the fixes.
# EasyShop E-Commerce API

A Spring Boot REST API that powers **EasyShop**, an online store where users can browse products by category,
search and filter products, and (as an admin) manage the store's catalog.

## Tech Stack
- Java 17, Spring Boot
- Spring Data JPA + MySQL
- Spring Security with JWT authentication
- JUnit 5 for unit tests
- Insomnia for API testing

  
### Phase 1: Categories
Implemented `CategoriesController` and `CategoryService` from stubs.

| Verb | URL | Who can use it |
|---|---|---|
| GET | `/categories` | Everyone |
| GET | `/categories/{id}` | Everyone |
| GET | `/categories/{id}/products` | Everyone |
| POST | `/categories` | Admin only |
| PUT | `/categories/{id}` | Admin only |
| DELETE | `/categories/{id}` | Admin only |

### Phase 2: Bug Fixes
**Bug 1: Search left out products.** `ProductService.search()` had an extra filter, `.filter(Product::isFeatured)`, that silently removed every product that wasn't featured. I removed it so searches return every matching product.

**Bug 2: Product stock didn't save.** `ProductService.update()` copied every field from the request except `stock`, so stock changes returned OK but never saved. I added the missing `existing.setStock(product.getStock())`.

Both fixes are covered by unit tests in `ProductServiceTest`.

## How to Run
1. Run `database/create_database_easyshop.sql` in MySQL Workbench
2. Open the project in IntelliJ and run `ECommerceApplication`
3. Open the EasyShop website (`index.html`) or test the API in Insomnia at `http://localhost:8080`
