package com.grocery.ordermanagement.repository;

import com.grocery.ordermanagement.entity.Customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {


}
