package com.grocery.ordermanagement.repository;

import com.grocery.ordermanagement.entity.OrderItem;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {


}
