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

## Architecture
<img width="692" height="622" alt="EasyShop drawio" src="https://github.com/user-attachments/assets/e35dbc3f-b939-457e-95df-3a6cbee7499a" />

## Screenshots

### EasyShop website
<img width="1913" height="1141" alt="Screenshot 2026-12-29 160526" src="https://github.com/user-attachments/assets/954a6caa-e660-4251-8c73-5897ad713abf" />

### Insomnia: Phase 1 tests (all passing)
<img width="1916" height="1148" alt="Screenshot 2026-12-29 133750" src="https://github.com/user-attachments/assets/f3c44141-94cb-4904-b9e2-7040e468beb4" />

### Insomnia: Phase 2 before and after the bug fixes
Before:
<img width="1914" height="1098" alt="Screenshot 2026-12-29 102852" src="https://github.com/user-attachments/assets/784aa1ac-7551-430f-938b-3d6707222e49" />
<img width="1914" height="1098" alt="Screenshot 2026-12-29 102852" src="https://github.com/user-attachments/assets/c7dcc0e8-796f-4d80-97fb-a8380d87f780" />

After:
<img width="1916" height="1148" alt="Screenshot 2026-12-29 133750" src="https://github.com/user-attachments/assets/b1063db0-e14b-4eaa-b34c-226baefbb0f2" />

### Unit tests
<img width="1904" height="1138" alt="Screenshot 2026-12-29 145333" src="https://github.com/user-attachments/assets/577fa05f-0111-41aa-8569-e9ad8490676b" />

## Interesting Piece of Code

This is the search logic in `ProductService.search()`:

```java
return products.stream()
               .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
               .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
               .filter(p -> subCategory == null || subCategory.equalsIgnoreCase(p.getSubCategory()))
               .toList();
```

This is where Bug 1 was hiding. There was one extra line, `.filter(Product::isFeatured)`, that kept only featured products, so every non-featured product disappeared from search results. I noticed that 
every product the API returned was featured, traced it to this line, and removed it. I also wrote a
unit test that failed when the bug was still in place.

### Future Versions 
- Order History
- Product Reviews and star rating
- Discount Code
- Customer Support
- Order tracking

## Project Board
https://github.com/users/ragustin220-tech/projects/2/views/1?layout=board
