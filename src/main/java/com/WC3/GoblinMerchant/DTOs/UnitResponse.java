package com.WC3.GoblinMerchant.DTOs;

import lombok.Data;

@Data
public class UnitResponse {
    private Long id;
    private String name;
    private int health;
    private int maxHealth;
    private int gold;
    private boolean alive;
}
