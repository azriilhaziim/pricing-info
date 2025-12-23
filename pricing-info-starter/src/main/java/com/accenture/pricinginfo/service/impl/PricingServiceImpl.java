package com.accenture.pricinginfo.service.impl;

import com.accenture.pricinginfo.dto.PricingForProductResponse;
import com.accenture.pricinginfo.dto.PricingInitializationResponse;
import com.accenture.pricinginfo.dto.ValidatePricingRequest;
import com.accenture.pricinginfo.dto.ValidatePricingResponse;
import com.accenture.pricinginfo.exception.BadRequestException;
import com.accenture.pricinginfo.model.entity.Pricing;
import com.accenture.pricinginfo.repository.PricingRepository;
import com.accenture.pricinginfo.repository.productMappingApi.ProductRepository;
import com.accenture.pricinginfo.repository.productMappingApi.dto.ProductIdResponse;
import com.accenture.pricinginfo.service.PricingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

// provide codes for all method in interface (how its done)
//class follow the interface
// concrete implmntation for all methods in an interface

@Service // register class as spring bean ( create, manage, inject where needed)
public class PricingServiceImpl implements PricingService {

    private final PricingRepository pricingRepository;
    private final ProductRepository productRepository;
//cons
    public PricingServiceImpl(
            PricingRepository pricingRepository, //(access to db)
            ProductRepository productRepository // call product code to map
    ) {
        this.pricingRepository = pricingRepository;
        this.productRepository = productRepository;
    }
// return all saved pricing entities to response dto
    @Override // method is overriding a method from parent/interface
    public PricingInitializationResponse initializeDatabase() {
        Pricing pricing1 = buildPricing("1234567", 1, "YEAR");
        Pricing pricing2 = buildPricing("12345678", 1, "YEAR");
        Pricing pricing3 = buildPricing("123457", 1, "YEAR");
        Pricing pricing4 = buildPricing("1234573", 6, "MONTHS");
        Pricing pricing5 = buildPricing("1234572", 9, "MONTHS");
        Pricing pricing6 = buildPricing("12345671", 2, "YEARS");

        List<Pricing> pricings = pricingRepository.saveAll(
                List.of(
                        pricing1,
                        pricing2,
                        pricing3,
                        pricing4,
                        pricing5,
                        pricing6
                )
        );

        return new PricingInitializationResponse(pricings);
    }

    private Pricing buildPricing(
            String productId,
            int minAllowedTerm,
            String minAllowedTermType
    ) {
        return Pricing
                .builder(productId, minAllowedTerm, minAllowedTermType)
                .build();
    }

    @Override
    public PricingForProductResponse getPricingByProductCode(String productCode) {
        ProductIdResponse productIdResponse = productRepository.getProductId(productCode);
        if (productIdResponse == null) {
            throw new BadRequestException(400, "Product code " + productCode + " not found", Map.of());
        }
        Pricing pricing = pricingRepository.findByProductId(productIdResponse.getProductId());
        if (pricing == null) {
            throw new BadRequestException(400, "Pricing for product code " + productCode +" not found", Map.of());
        }

        // Combine minAllowedTerm and minAllowedTermType for response
        String combinedMinAllowedTerm = pricing.getMinAllowedTerm() + "_" + pricing.getMinAllowedTermType();

        return new PricingForProductResponse(
                pricing.getInterestRate(),
                pricing.getMinDepositAmount(),
                pricing.getMaxDepositAmount(),
                combinedMinAllowedTerm);
    }

    @Override
    public ValidatePricingResponse validatePricing(ValidatePricingRequest request) {
        Pricing pricing = pricingRepository.findByProductId(request.getProductId());// get pricing entity from db use prodct id
        if (pricing == null) {
            throw new BadRequestException(400, "Product id "+ request.getProductId()+" not found.", Map.of());
        }

        if (!areInterestRatesEqual(pricing, request)) {
            return new ValidatePricingResponse(false, "The interest rate is incorrect");
        }
        if (!isValidTerm(pricing, request)) {
            return new ValidatePricingResponse(false, "The term is incorrect");
        }
        return new ValidatePricingResponse(true, "");
    }

    // compares interest rates using BigDecimal
    private boolean areInterestRatesEqual(Pricing pricing, ValidatePricingRequest request) {
        if (pricing.getInterestRate() == null || request.getInterestRate() == null)
            return false;
        return pricing.getInterestRate().compareTo(request.getInterestRate()) == 0;
        //compare numerically
        // not consider scale also compre to .equals
    }

    // compares by separate first
    private boolean isValidTerm(Pricing pricing, ValidatePricingRequest request) {
        String minAllowedTermRequest = request.getMinAllowedTerm();
        if (minAllowedTermRequest != null) {
            String[] parts = minAllowedTermRequest.split("_", 2);
            if (parts.length == 2) {
                try {
                    int term = Integer.parseInt(parts[0]); // convrt 1prt frm string to int
                    String termType = parts[1];
                    return (pricing.getMinAllowedTerm() == term)
                            && pricing.getMinAllowedTermType().equalsIgnoreCase(termType);
                } catch (NumberFormatException e) {
                    return false;
                }
            }
        }
        return false;
    }
}

//
//    @Override
//    public ValidatePricingResponse validatePricing(ValidatePricingRequest request) {
//        Pricing pricing = pricingRepository.findByProductId(request.getProductId());
//        if (pricing == null) {
//            return new ValidatePricingResponse(false, "Product not found");
//        }
//
//
//        boolean validInterest = pricing.getInterestRate().compareTo(request.getInterestRate()) == 0;
//
//        boolean validTerm = false;
//        String minAllowedTermRequest = request.getMinAllowedTerm();
//        if (minAllowedTermRequest != null) {
//            String[] parts = minAllowedTermRequest.split("_", 2);
//            if (parts.length == 2) {
//                try {
//                    int term = Integer.parseInt(parts[0]);
//                    String termType = parts[1];
//
//                    validTerm = (pricing.getMinAllowedTerm() == term)
//                            && pricing.getMinAllowedTermType().equalsIgnoreCase(termType);
//                } catch (NumberFormatException e) {
//                    validTerm = false;
//                }
//            }
//        }
//
//        if (!validInterest) {
//            return new ValidatePricingResponse(false, "The interest rate is incorrect");
//        }
//        if (!validTerm) {
//            return new ValidatePricingResponse(false, "The term is incorrect");
//        }
//        return new ValidatePricingResponse(true, "");
//    }
//}


//    @Override
//    public ValidatePricingResponse validatePricing(ValidatePricingRequest request) {
//        Pricing pricing = pricingRepository.findByProductId(request.getProductId());
//        if (pricing == null) {
//            throw new BadRequestException(400, "Product ID not found: " + request.getProductId(), Map.of());
//        }
//
//
//        boolean validInterest = pricing.getInterestRate().compareTo(request.getInterestRate()) == 0;
//
//        String reqMinAllowedTerm = request.getMinAllowedTerm();
//        boolean validTerm = false;
//        if (reqMinAllowedTerm != null) {
//            String[] parts = reqMinAllowedTerm.split("_", 2);
//            if (parts.length == 2) {
//                try {
//                    int reqTerm = Integer.parseInt(parts[0]);
//                    String reqTermType = parts[1];
//                    validTerm = pricing.getMinAllowedTerm() == reqTerm &&
//                            pricing.getMinAllowedTermType().equalsIgnoreCase(reqTermType);
//                } catch (NumberFormatException ex) {
//                    validTerm = false;
//                }
//            }
//        }
//
//        if (!validInterest) {
//            return new ValidatePricingResponse(false, "The interest rate is incorrect");
//        }
//        if (!validTerm) {
//            return new ValidatePricingResponse(false, "The term is incorrect");
//        }
//        return new ValidatePricingResponse(true, "");
//    }

