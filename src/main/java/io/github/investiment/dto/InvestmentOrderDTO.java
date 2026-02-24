package io.github.investiment.dto;

import java.math.BigDecimal;

public class InvestmentOrderDTO {
    private String clientId;
    private String productId;
    private BigDecimal amount;
    
    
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

    
}
