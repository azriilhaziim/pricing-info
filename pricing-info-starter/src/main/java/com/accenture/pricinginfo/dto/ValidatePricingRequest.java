package com.accenture.pricinginfo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

// as input for validatepricing
public class ValidatePricingRequest {
    private String productId;
    private BigDecimal interestRate;

    @JsonProperty("term") // make term is the term in json for minallowed term
    private String minAllowedTerm;


    public ValidatePricingRequest() {

    }

    public ValidatePricingRequest(String productId, BigDecimal interestRate, String minAllowedTerm) {
        this.productId = productId;
        this.interestRate = interestRate;
        this.minAllowedTerm = minAllowedTerm;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public String getMinAllowedTerm() {
        return minAllowedTerm; }

    public void setMinAllowedTerm(String minAllowedTerm) {
        this.minAllowedTerm = minAllowedTerm; }
}

