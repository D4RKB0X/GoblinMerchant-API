package com.WC3.GoblinMerchant.Controllers;

import com.WC3.GoblinMerchant.DTOs.UnitRequest;
import com.WC3.GoblinMerchant.DTOs.UnitResponse;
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
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/units")
@CrossOrigin(origins = "http://localhost:5173")
public class UnitController {

    @Autowired
    private GoblinMerchantService goblinMerchantService;

    @PostMapping("/create")
    public ResponseEntity<UnitResponse> createUnit (@RequestBody UnitRequest inputRequest) {
        return ResponseEntity.ok(goblinMerchantService.createUnit(inputRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UnitResponse> getUnit (@PathVariable Long id) {
        return ResponseEntity.ok(goblinMerchantService.getUnit(id));
    }

    @PostMapping("/buy")
    public ResponseEntity<UnitResponse> buyItem( @RequestParam Long unitId, @RequestParam Long itemId) {
        return ResponseEntity.ok(goblinMerchantService.buyItem(unitId, itemId));
    }
}