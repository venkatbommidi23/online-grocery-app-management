package com.grocery.ordermanagement.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.grocery.ordermanagement.repository.CustomerRepository;
import com.grocery.ordermanagement.repository.GroceryItemRepository;
import com.grocery.ordermanagement.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.Map;
//import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.grocery.ordermanagement.entity.Order;
import com.grocery.ordermanagement.entity.OrderItem;
import com.grocery.ordermanagement.entity.Customer;
import com.grocery.ordermanagement.entity.GroceryItem;


@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    private final GroceryItemRepository groceryItemRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository,GroceryItemRepository groceryItemRepository){
           this.orderRepository= orderRepository;
           this.customerRepository=customerRepository;
           this.groceryItemRepository=groceryItemRepository;        
    }

    @Transactional
    // @Transactional ante entire order operation oka single transaction la execute
    // avuthundi.
    // Example: 1st item stock reduce ayyaka, 2nd item ki sufficient stock lekapothe
    // error throw avuthundi.
    // Appudu 1st item stock reduction tho saha anni database changes rollback
    // avuthayi.
    // Ante complete order successful ayithe ne changes database lo save avuthayi.
    // Madhyalo ekkadaina fail ayithe, ye changes kuda save avvav
    public Order placeOrder(Long customerId,Map<Long,Integer> requestedItems){

        if(requestedItems == null || requestedItems.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"requestedItem are empty...Please enter the valid inputs");
        }

        Customer customer= customerRepository.findById(customerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer not found exception with Id" + customerId));
        Order order = new Order();

        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(0.0);

        //Initialize totalPrice

        double totalPrice = 0.0;
        
        for(Map.Entry<Long,Integer> entry : requestedItems.entrySet()){
            Long itemId=entry.getKey();

            Integer requestedQuantity=entry.getValue();

            // Validate RequestQuantity

            if (requestedQuantity == null || requestedQuantity <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantity must be greater than Zero");
            }

            //Find GroceryItem

            GroceryItem groceryItem = groceryItemRepository.findById(itemId).orElseThrow(()-> new RuntimeException("The GroceryItem is not found" + itemId));

            //check Availabile stock
            if(groceryItem.getQuantity() < requestedQuantity ){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Insufficient stock for"+ groceryItem.getName());
            }

            //Create an OrderItem

            OrderItem orderItem= new OrderItem();

            orderItem.setOrder(order);

            orderItem.setGroceryItem(groceryItem);

            orderItem.setQuantity(requestedQuantity);

            orderItem.setPrice(groceryItem.getPrice());

            //Calculate totalPrice

            totalPrice+= groceryItem.getPrice() * requestedQuantity;

            //Reduce groceryQuantity

            groceryItem.setQuantity(groceryItem.getQuantity() - requestedQuantity );

            //Add orderItem to oder

            order.getOrderItems().add(orderItem);

        }

        //set final orderPrice

        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);

    }
}
