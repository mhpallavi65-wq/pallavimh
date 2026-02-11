package com.tnsif.shop;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shops")
@CrossOrigin(origins = "*") 
public class ShopController {

    @Autowired
    private ShopService service;

    
    @GetMapping
    public ResponseEntity<List<Shop>> list() {
        List<Shop> shops = service.listAll();
        if (shops.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(shops, HttpStatus.OK);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Shop> get(@PathVariable Integer id) {
        try {
            Shop shop = service.get(id);
            return new ResponseEntity<>(shop, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

   
    @PostMapping
    public ResponseEntity<String> add(@RequestBody Shop shop) {
        service.save(shop);
        return new ResponseEntity<>("Shop created successfully!", HttpStatus.CREATED);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@RequestBody Shop shop, @PathVariable Integer id) {
        try {
            Shop existingShop = service.get(id);
            shop.setShopId(id); // ensure same ID is retained
            service.save(shop);
            return new ResponseEntity<>("Shop updated successfully!", HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>("Shop not found!", HttpStatus.NOT_FOUND);
        }
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        try {
            service.delete(id);
            return new ResponseEntity<>("Shop deleted successfully!", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error deleting shop!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
