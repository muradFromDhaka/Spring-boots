package com.abc.springRestCRUD.controller;

import com.abc.springRestCRUD.entity.Product;
import com.abc.springRestCRUD.repository.ProductRepository;
import com.abc.springRestCRUD.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	public List<Product> getAllProducts() {
		return productService.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable Long id) {
		return productService.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Product> createProduct(@org.springframework.web.bind.annotation.RequestBody Product product) {
		return ResponseEntity.ok(productService.create(product));
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
		return ResponseEntity.ok(productService.update(id, product));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/desc")
	public List<Product> desc() {
		return productService.desc();
	}
	
	
//	
//	@GetMapping("/name/{name}")
//	public List<Product> getProductByName(@PathVariable String name){
//		return productService.getAllProductfindByName(name);
//	}
//	
	
	
	@GetMapping("/name/{name}")
	public ResponseEntity<List<Product>> getProductByName(@PathVariable String name) {
	    List<Product> products = productService.getAllProductfindByName(name);

	    if (products.isEmpty()) {
	        return ResponseEntity.notFound().build(); // Or return empty list with 200 OK
	    }

	    return ResponseEntity.ok(products);
	}

	
	
	@GetMapping("/searchByNameAndPrice")
	public List<Product> getProductByName(
			 @RequestParam(required =false, defaultValue="test") String name,
			 @RequestParam BigDecimal minPrice,
			 @RequestParam BigDecimal maxPrice) {
		
		return productService.getAllByNameAndPrice(name,minPrice,maxPrice);
	
	}
	
	
	@GetMapping("/search")
	public List<Product> searchProduct(
			 @RequestParam(required =false) String name,
			 @RequestParam Long category,
			 @RequestParam BigDecimal minPrice,
			 @RequestParam BigDecimal maxPrice) {
		
		return productService.getProduct(name,category,minPrice,maxPrice);
	
	}
	
	
	
	
	@GetMapping("/advencedSearch")
	public Page<Product> searchProduct(
			 @RequestParam(required =false) String name,
			 @RequestParam(required =false) Long categoryId,
			 @RequestParam(required =false) BigDecimal minPrice,
			 @RequestParam(required =false) BigDecimal maxPrice,
			 @RequestParam(defaultValue ="0") int page,
			 @RequestParam(defaultValue ="10") int size,
			 @RequestParam(defaultValue ="id") String sortBy,
			 @RequestParam(defaultValue ="asc") String direction) {
		
		return productService.searchProductsAdvenced(name,categoryId,minPrice,maxPrice, page, size, sortBy, direction);
	
	}
	
	
	
}
