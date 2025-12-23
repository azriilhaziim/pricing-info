package com.accenture.pricinginfo.dto;

import java.math.BigDecimal;

//carry data between
//what been return for getpricing(cons get set)
public class PricingForProductResponse {
    private BigDecimal interestRate;
    private BigDecimal minDepositAmount;
    private BigDecimal maxDepositAmount;
    private String minAllowedTerm; // combine the type & value for term

    public PricingForProductResponse() {}

    public PricingForProductResponse(BigDecimal interestRate, BigDecimal minDepositAmount, BigDecimal maxDepositAmount, String minAllowedTerm) {
        this.interestRate = interestRate;
        this.minDepositAmount = minDepositAmount;
        this.maxDepositAmount = maxDepositAmount;
        this.minAllowedTerm = minAllowedTerm;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    public BigDecimal getMinDepositAmount() {
        return minDepositAmount;
    }
    public void setMinDepositAmount(BigDecimal minDepositAmount) {
        this.minDepositAmount = minDepositAmount;
    }
    public BigDecimal getMaxDepositAmount() {
        return maxDepositAmount;
    }
    public void setMaxDepositAmount(BigDecimal maxDepositAmount) {
        this.maxDepositAmount = maxDepositAmount;
    }
    public String getMinAllowedTerm() {
        return minAllowedTerm;
    }
    public void setMinAllowedTerm(String minAllowedTerm) {
        this.minAllowedTerm = minAllowedTerm;
    }
}


//package com.accenture.pricinginfo.dto;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//
//public class PricingForProductResponse {
//    private String productId;
//    private BigDecimal minDepositAmount;
//    private BigDecimal maxDepositAmount;
//    private LocalDate effectiveDate;
//    private int minAllowedTerm;
//    private String minAllowedTermType;
//    private BigDecimal interestRate;
//
//
//    public PricingForProductResponse(String productId, BigDecimal minDepositAmount, BigDecimal maxDepositAmount,
//                                     LocalDate effectiveDate, int minAllowedTerm, String minAllowedTermType, BigDecimal interestRate) {
//        this.productId = productId;
//        this.minDepositAmount = minDepositAmount;
//        this.maxDepositAmount = maxDepositAmount;
//        this.effectiveDate = effectiveDate;
//        this.minAllowedTerm = minAllowedTerm;
//        this.minAllowedTermType = minAllowedTermType;
//        this.interestRate = interestRate;
//    }
//
//    public String getProductId() { return productId; }
//    public BigDecimal getMinDepositAmount() { return minDepositAmount; }
//    public BigDecimal getMaxDepositAmount() { return maxDepositAmount; }
//    public LocalDate getEffectiveDate() { return effectiveDate; }
//    public int getMinAllowedTerm() { return minAllowedTerm; }
//    public String getMinAllowedTermType() { return minAllowedTermType; }
//    public BigDecimal getInterestRate() { return interestRate; }
//}
