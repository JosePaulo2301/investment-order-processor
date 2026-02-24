package io.github.investiment.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import io.github.investiment.enums.OrderStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "investment_order")
public class InvestmentOrder {

    @Id
    @GeneratedValue

    private UUID id;
    private String clientId;
    private String productId;
    private BigDecimal amount;

    private OrderStatus  status;

    private LocalDateTime createAt;
    private LocalDateTime processed;


    
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    public String getProductId() {
        return productId;
    }
    public void setProductId(String productId) {
        this.productId = productId;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public LocalDateTime getCreateAt() {
        return createAt;
    }
    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
    public LocalDateTime getProcessed() {
        return processed;
    }
    public void setProcessed(LocalDateTime processed) {
        this.processed = processed;
    }
    
    

    
}
