package com.WC3.GoblinMerchant.Controllers;

import com.WC3.GoblinMerchant.DTOs.ItemRequest;
import com.WC3.GoblinMerchant.DTOs.ItemResponse;
import com.WC3.GoblinMerchant.Services.GoblinMerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:5173")
public class ItemController {

    @Autowired
    private GoblinMerchantService goblinMerchantService;

    @PostMapping("/create")
    public ResponseEntity<ItemResponse> createItem (@RequestBody ItemRequest inputRequest) {
        return ResponseEntity.ok(goblinMerchantService.createItem(inputRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItem (@PathVariable Long id) {
        return ResponseEntity.ok(goblinMerchantService.getItem(id));
    }
}
