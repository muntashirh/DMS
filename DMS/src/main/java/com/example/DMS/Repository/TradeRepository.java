package com.example.DMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeRepository extends JpaRepository<TradeRepository, Long> {
    Boolean existsByTradeId(Long tradeId);
}
