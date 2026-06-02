package com.WC3.GoblinMerchant.Repositories;

import com.WC3.GoblinMerchant.Entities.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository <Item, Long> {}