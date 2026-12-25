package com.grocery.ordermanagement.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.grocery.ordermanagement.entity.GroceryItem;
import com.grocery.ordermanagement.repository.GroceryItemRepository;

@Service
public class GroceryItemService {

    private final GroceryItemRepository groceryItemRepository;

    public GroceryItemService(GroceryItemRepository groceryItemRepository) {
        this.groceryItemRepository = groceryItemRepository;
    }

    public GroceryItem createGroceryItem(GroceryItem groceryItem){
        return groceryItemRepository.save(groceryItem);
    }

    public List<GroceryItem> getAllGroceryItems(){
        return groceryItemRepository.findAll();
    }

    public GroceryItem getGroceryItemById(Long id){
        return groceryItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Grocery item not found"));
    }

    public GroceryItem updateGroceryItem(Long id,GroceryItem updatedItem){
        GroceryItem existingGroceryItem= groceryItemRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"groceryItem not found with id:" + id));
        existingGroceryItem.setName(updatedItem.getName());

        existingGroceryItem.setCategory(updatedItem.getCategory());

        existingGroceryItem.setQuantity(updatedItem.getQuantity());

        existingGroceryItem.setPrice(updatedItem.getPrice());

        return groceryItemRepository.save(existingGroceryItem);


    }

    public void deleteGroceryItem(Long id){
        groceryItemRepository.deleteById(id);

    }

    


}
