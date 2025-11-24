package com.Mendez.Lab_7;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

// Annotation Requirement: Apply the correct Stereotype Annotation (@RestController) [cite: 42, 43]
@RestController
// Use @RequestMapping("/api/products") at the class level to define the base path [cite: 44]
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Inject the ProductService using constructor injection [cite: 45]
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // --- 1. READ ALL Products ---
    // HTTP Verb: GET, Mapping: @GetMapping, URL Path: /api/products, Response: 200 OK [cite: 48]
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        // Must return the full list of products and the HTTP status 200 OK [cite: 57]
        List<Product> products = productService.findAll();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    // --- 2. READ ONE Product ---
    // HTTP Verb: GET, Mapping: @GetMapping, URL Path: /api/products/{id}, Response: 200 OK or 404 Not Found [cite: 48]
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) { // Use @PathVariable [cite: 59]
        Optional<Product> productOpt = productService.findById(id);

        if (productOpt.isPresent()) {
            // Success: If the product exists, return the product object and 200 OK [cite: 60]
            return new ResponseEntity<>(productOpt.get(), HttpStatus.OK);
        } else {
            // Error Handling: If the product does not exist, return HTTP status 404 Not Found [cite: 61, 62]
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // --- 3. CREATE a new Product ---
    // HTTP Verb: POST, Mapping: @PostMapping, URL Path: /api/products, Response: 201 Created [cite: 48]
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product newProduct) { // Use @RequestBody [cite: 64]
        // In the service, a new, unique ID is assigned (simulate auto-increment) [cite: 65]
        Product createdProduct = productService.save(newProduct);
        // Success: Return the newly created product and the mandatory HTTP status 201 Created [cite: 66]
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    // --- 4. UPDATE an existing Product ---
    // HTTP Verb: PUT, Mapping: @PutMapping, URL Path: /api/products/{id}, Response: 200 OK or 404 Not Found [cite: 48]
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
        // Accept both the path variable ID and the request body data [cite: 69]
        Product result = productService.update(id, updatedProduct);

        if (result != null) {
            // Success: If the product ID exists and is updated, return the updated product and 200 OK [cite: 70]
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else {
            // Error Handling: If the product ID does not exist, return 404 Not Found [cite: 71]
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // --- 5. DELETE a Product ---
    // HTTP Verb: DELETE, Mapping: @DeleteMapping, URL Path: /api/products/{id}, Response: 200 OK (or 204 No Content) [cite: 48, 49]
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.delete(id);

        if (deleted) {
            // Success: Return 204 No Content (a common standard for successful deletes)
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // If the product wasn't found to delete, return 404 Not Found
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}