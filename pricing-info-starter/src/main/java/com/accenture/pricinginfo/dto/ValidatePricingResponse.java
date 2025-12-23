package com.accenture.pricinginfo.dto;

// returned validatepricing
public class ValidatePricingResponse {
    private boolean isValid;
    private String notValidReason;

    public ValidatePricingResponse() {

    }
    public ValidatePricingResponse(boolean isValid, String notValidReason) {
        this.isValid = isValid;
        this.notValidReason = notValidReason;
    }
    public boolean isValid() {
        return isValid;
    }
    public void setValid(boolean valid) {
        isValid = valid;
    }
    public String getNotValidReason() {
        return notValidReason;
    }
    public void setNotValidReason(String notValidReason) {
        this.notValidReason = notValidReason;
    }

}