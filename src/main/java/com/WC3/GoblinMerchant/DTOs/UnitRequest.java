package com.WC3.GoblinMerchant.DTOs;

import lombok.Data;

@Data
public class UnitRequest {
    private String name;
    private int health;
    private int maxHealth;
    private int gold;
}
