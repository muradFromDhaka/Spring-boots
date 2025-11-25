package com.abc.springRestCRUD.repository;

import com.abc.springRestCRUD.entity.Product;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByOrderByNameDesc();

	List<Product> findByStockQuantityGreaterThanOrderByNameDesc(Integer stockQuantity);

	@Query(value = "SELECT * FROM products WHERE LOWER(name) LIKE LOWER(CONCAT('%', :nameParam, '%'))", nativeQuery = true)
	List<Product> getByName(@Param("nameParam") String name);

	@Query(value = "SELECT * FROM products WHERE LOWER(name) LIKE LOWER(CONCAT('%', :nameParam, '%')) and price between :minPrice and :maxPrice", nativeQuery = true)
	List<Product> getAllByNameAndPrice(
			@Param("nameParam") String name,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice);
	
	
	
	
	@Query("""
			select p from Product p
			where (:name Is null or Lower(p.name) LIke LOWER(CONCAT('%', :nameParam, '%')))
			and (:categoryId is null or p.category.id = :category)
			and (:minPrice is null or p.price >= :minPrice)
			and(:maxPrice is null or p.price <= :maxPrice)
			 """)
	List<Product> searchProducts(
			@Param("nameParam") String name,
			@Param("categoryId") Long categoryId,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice
			);

	
	@Query("""
			select p from Product p
			where (:name Is null or Lower(p.name) LIke LOWER(CONCAT('%', :nameParam, '%')))
			and (:categoryId is null or p.category.id = :category)
			and (:minPrice is null or p.price >= :minPrice)
			and(:maxPrice is null or p.price <= :maxPrice)
			 """)
	Page<Product> searchProductsAdvenced(
			@Param("nameParam") String name,
			@Param("categoryId") Long categoryId,
			@Param("minPrice") BigDecimal minPrice,
			@Param("maxPrice") BigDecimal maxPrice,
			Pageable pageable
			);

	

}
