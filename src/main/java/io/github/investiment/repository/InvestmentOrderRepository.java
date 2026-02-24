package io.github.investiment.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.investiment.domain.InvestmentOrder;

public interface InvestmentOrderRepository extends JpaRepository<InvestmentOrder, UUID>{
    
    List<InvestmentOrder> findyClientId(String clientId);
    
}
