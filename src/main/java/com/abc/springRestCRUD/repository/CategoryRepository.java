package com.abc.springRestCRUD.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abc.springRestCRUD.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{

}
