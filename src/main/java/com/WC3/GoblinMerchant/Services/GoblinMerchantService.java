package com.WC3.GoblinMerchant.Services;

import com.WC3.GoblinMerchant.DTOs.ItemRequest;
import com.WC3.GoblinMerchant.DTOs.ItemResponse;
import com.WC3.GoblinMerchant.DTOs.UnitRequest;
import com.WC3.GoblinMerchant.DTOs.UnitResponse;
import com.WC3.GoblinMerchant.Entities.Item;
import com.WC3.GoblinMerchant.Entities.Unit;
import com.WC3.GoblinMerchant.Repositories.ItemRepository;
import com.WC3.GoblinMerchant.Repositories.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GoblinMerchantService {

    private final UnitRepository unitRepository;
    private final ItemRepository itemRepository;

    public UnitResponse createUnit(UnitRequest inputRequest) {
        Unit newUnit = new Unit();

        newUnit.setName(inputRequest.getName());
        newUnit.setHealth(inputRequest.getHealth());
        newUnit.setMaxHealth(inputRequest.getMaxHealth());
        newUnit.setGold(inputRequest.getGold());
        newUnit.setAlive(true);

        Unit saveUnit = unitRepository.save(newUnit);
        return mapToUnitResponse(saveUnit);
    }

    public ItemResponse createItem(ItemRequest inputRequest) {
        Item newItem = new Item();

        newItem.setName(inputRequest.getName());
        newItem.setCost(inputRequest.getCost());
        newItem.setStock(inputRequest.getStock());
        newItem.setHealAmount(inputRequest.getHealAmount());

        Item saveItem = itemRepository.save(newItem);
        return mapToItemResponse(saveItem);
    }

    public UnitResponse buyItem(Long unitId, Long itemId) {
        Unit inputUnit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Unit not found with ID: " + unitId));

        Item inputItem = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + itemId));

        if(!inputUnit.isAlive()) {
            throw new RuntimeException(inputUnit.getName() + " is dead, can't buy items!");
        }

        if(inputItem.getStock() <= 0) {
            throw new RuntimeException(inputItem.getName() + " is out of stock!");
        }

        if(inputUnit.getGold() < inputItem.getCost()) {
            throw new RuntimeException("Not enough gold!");
        }

        if(inputUnit.getHealth() == inputUnit.getMaxHealth()) {
            throw new RuntimeException(inputUnit.getName() + " is already at full health!");
        }

        inputUnit.setGold(inputUnit.getGold() - inputItem.getCost());
        inputUnit.setHealth(Math.min(inputUnit.getHealth() + inputItem.getHealAmount(), inputUnit.getMaxHealth()));
        inputItem.setStock(inputItem.getStock() - 1);

        itemRepository.save(inputItem);
        return mapToUnitResponse(unitRepository.save(inputUnit));
    }

    public UnitResponse getUnit(Long id) {
        Unit inputUnit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with ID: " + id));

        return mapToUnitResponse(inputUnit);
    }

    public ItemResponse getItem(Long id) {
        Item inputItem = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + id));

        return mapToItemResponse(inputItem);
    }

    public UnitResponse mapToUnitResponse(Unit inputUnit) {
        UnitResponse inputResponse = new UnitResponse();

        inputResponse.setId(inputUnit.getId());
        inputResponse.setName(inputUnit.getName());
        inputResponse.setHealth(inputUnit.getHealth());
        inputResponse.setMaxHealth(inputUnit.getMaxHealth());
        inputResponse.setGold(inputUnit.getGold());
        inputResponse.setAlive(inputUnit.isAlive());

        return inputResponse;
    }

    public ItemResponse mapToItemResponse(Item inputItem) {
        ItemResponse inputResponse = new ItemResponse();

        inputResponse.setId(inputItem.getId());
        inputResponse.setName(inputItem.getName());
        inputResponse.setCost(inputItem.getCost());
        inputResponse.setStock(inputItem.getStock());
        inputResponse.setHealAmount(inputItem.getHealAmount());

        return inputResponse;
    }
}