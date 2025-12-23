package com.accenture.pricinginfo.controller;

import com.accenture.pricinginfo.dto.PricingForProductResponse;
import com.accenture.pricinginfo.dto.PricingInitializationResponse;
import com.accenture.pricinginfo.dto.ValidatePricingRequest;
import com.accenture.pricinginfo.dto.ValidatePricingResponse;
import com.accenture.pricinginfo.service.PricingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ms-pricing-info")
public class PricingController {


    private final PricingService pricingService;// business logic

    public PricingController(PricingService pricingService) {

        this.pricingService = pricingService;
    }

    //handles http req
    @PostMapping("/initializeDatabase")
    public PricingInitializationResponse initializePricing() {return this.pricingService.initializeDatabase();}

    @GetMapping("/getPricing/{productCode}")
    public ResponseEntity<PricingForProductResponse> getPricing(@PathVariable String productCode) {
        return ResponseEntity.ok(pricingService.getPricingByProductCode(productCode));
    }

    @PostMapping("/validatePricing")
    public ResponseEntity<ValidatePricingResponse> validatePricing(@RequestBody ValidatePricingRequest request) {
        return ResponseEntity.ok(pricingService.validatePricing(request));
    }

}
