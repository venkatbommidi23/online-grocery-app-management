package com.grocery.ordermanagement.repository;

import com.grocery.ordermanagement.entity.Order;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
