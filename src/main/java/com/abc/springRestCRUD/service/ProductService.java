package com.abc.springRestCRUD.service;


import com.abc.springRestCRUD.entity.Product;
import com.abc.springRestCRUD.repository.ProductRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

//    @Autowired
//    ProductRepository repo;

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> getAll(){
        return  productRepository.findAll();
    }

    public Optional<Product> getById(Long id){
        return productRepository.findById(id);
    }

    public Product create(Product product){
        return productRepository.save(product);
    }

    public Product update(Long id, Product updatedProduct){
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

//        existing.setName(updatedProduct.getName());
//        existing.setDescription(updatedProduct.getDescription());
//        existing.setPrice(updatedProduct.getPrice());
//        existing.setStockQuantity(updatedProduct.getStockQuantity());
//        existing.setCategory(updatedProduct.getCategory());
//        existing.setAvailable(updatedProduct.getAvailable());
//        existing.setReleaseDate(updatedProduct.getReleaseDate());
//        existing.setImageUrls(updatedProduct.getImageUrls());
//        existing.setRating(updatedProduct.getRating());
        System.out.println("-------------------" +  updatedProduct);

        BeanUtils.copyProperties(updatedProduct,existing);
        return productRepository.save(existing);
    }


    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
    
    
    
    
    public List<Product> desc() {
    	return productRepository.findByOrderByNameDesc();
    }
    
    
    public List<Product> stock() {
    	return productRepository.findByStockQuantityGreaterThanOrderByNameDesc(null);
    }
    
    
    public List<Product> getAllProductfindByName(String name){
    	return productRepository.getByName(name);
    }

	public List<Product> getAllByNameAndPrice(String name, BigDecimal minPrice, BigDecimal maxPrice) {
		return productRepository.getAllByNameAndPrice(name,minPrice,maxPrice);
	}
    
    
	public List<Product> getProduct(String name,Long categoryId, BigDecimal minPrice, BigDecimal maxPrice) {
		return productRepository.searchProducts(name,categoryId,minPrice,maxPrice);
	}

	public Page<Product> searchProductsAdvenced(String name, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice, int page,
			int size, String sortBy, String direction) {
		
		 Sort sort =direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		 
		 Pageable pageable = PageRequest.of(page, page, sort);
		
		return productRepository.searchProductsAdvenced(name,categoryId, minPrice, maxPrice, pageable);
	}
	
	
	
	
}
