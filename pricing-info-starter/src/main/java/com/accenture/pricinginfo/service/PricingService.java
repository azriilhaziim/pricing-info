package com.accenture.pricinginfo.service;

import com.accenture.pricinginfo.dto.PricingForProductResponse;
import com.accenture.pricinginfo.dto.PricingInitializationResponse;
import com.accenture.pricinginfo.dto.ValidatePricingRequest;
import com.accenture.pricinginfo.dto.ValidatePricingResponse;

//declares business ops/method, service layer provide wthout any implementation
// what ops available
// decoupling(easy change implmntn-business rule withot changing controller)
// easier to extends functionality
// abstract and public constuctor
// what should be done
public interface PricingService {

    PricingInitializationResponse initializeDatabase();
    PricingForProductResponse getPricingByProductCode(String productCode);
    ValidatePricingResponse validatePricing(ValidatePricingRequest request);
}
