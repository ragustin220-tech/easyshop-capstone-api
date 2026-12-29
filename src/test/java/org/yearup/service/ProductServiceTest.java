package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductServiceTest
{
    @Autowired
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    public void setup()
    {
        // build the real service on top of the test database
        productService = new ProductService(productRepository);
    }

    // Bug 1: search used to hide products that were not featured
    @Test
    public void search_withNoFilters_shouldReturnAllProducts()
    {
        // arrange
        int expected = productRepository.findAll().size();

        // act
        List<Product> actual = productService.search(null, null, null, null);

        // assert
        assertEquals(expected, actual.size(), "Because a search with no filters should return every product, featured or not.");
    }

    // Bug 2: update used to ignore the stock value
    @Test
    public void update_shouldSaveTheNewStock()
    {
        // arrange
        Product existing = productRepository.findAll().get(0);
        Product changes = new Product(0, existing.getName(), existing.getPrice(), existing.getCategoryId(),
                existing.getDescription(), existing.getSubCategory(), 42, existing.isFeatured(), existing.getImageUrl());

        // act
        productService.update(existing.getProductId(), changes);

        // assert
        Product actual = productRepository.findById(existing.getProductId()).orElseThrow();
        assertEquals(42, actual.getStock(), "Because updating a product should save its new stock.");
    }
}