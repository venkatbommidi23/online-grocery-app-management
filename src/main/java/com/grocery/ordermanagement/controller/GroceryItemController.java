package com.grocery.ordermanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grocery.ordermanagement.entity.GroceryItem;
import com.grocery.ordermanagement.service.GroceryItemService;


@RequestMapping("/api/grocery-items")
@RestController
public class GroceryItemController {

    private final GroceryItemService groceryItemService;

    public GroceryItemController(GroceryItemService groceryItemService){
        this.groceryItemService= groceryItemService;
    }

    @PostMapping
    public GroceryItem createGroceryItem(@RequestBody GroceryItem groceryItem){
        return groceryItemService.createGroceryItem(groceryItem);
 
    }

    @GetMapping("/{groceryItemId}")
    public GroceryItem getGroceryItemById(@PathVariable("groceryItemId") Long groceryItemId){
        return groceryItemService.getGroceryItemById(groceryItemId);
    }

    @GetMapping
    public List<GroceryItem> getAllGroceryItems(){
        return groceryItemService.getAllGroceryItems();
        
    }

    @PutMapping("/{groceryId}")
    public GroceryItem updateGroceryItem(@PathVariable("groceryId") Long groceryId,@RequestBody GroceryItem groceryItem){

        return groceryItemService.updateGroceryItem(groceryId,groceryItem);

    }
    
    @DeleteMapping("/{groceryId}")
    public void deleteGroceryItem(@PathVariable("groceryId") Long groceryId){
        groceryItemService.deleteGroceryItem(groceryId);

    }
}


