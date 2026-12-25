package com.grocery.ordermanagement.repository;

import com.grocery.ordermanagement.entity.GroceryItem;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {
    

}
