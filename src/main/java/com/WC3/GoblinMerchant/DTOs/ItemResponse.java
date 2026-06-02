package com.WC3.GoblinMerchant.DTOs;

import lombok.Data;

@Data
public class ItemResponse {
    private Long id;
    private String name;
    private int cost;
    private int stock;
    private int healAmount;
}
