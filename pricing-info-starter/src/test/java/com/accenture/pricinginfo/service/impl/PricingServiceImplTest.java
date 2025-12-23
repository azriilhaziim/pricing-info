package com.accenture.pricinginfo.service.impl;

import com.accenture.pricinginfo.dto.PricingForProductResponse;
import com.accenture.pricinginfo.dto.ValidatePricingRequest;
import com.accenture.pricinginfo.dto.ValidatePricingResponse;
import com.accenture.pricinginfo.exception.BadRequestException;
import com.accenture.pricinginfo.model.entity.Pricing;
import com.accenture.pricinginfo.repository.PricingRepository;
import com.accenture.pricinginfo.repository.productMappingApi.ProductRepository;
import com.accenture.pricinginfo.repository.productMappingApi.dto.ProductIdResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PricingServiceImplTest {
    private PricingRepository pricingRepository; //(mock without touching the real)
    private ProductRepository productRepository; // blank version of repo just a fake object
    private PricingServiceImpl pricingService;

    @BeforeEach // method to be run before each test
    void setUp() {
        pricingRepository = mock(PricingRepository.class);
        productRepository = mock(ProductRepository.class);
        pricingService = new PricingServiceImpl(pricingRepository, productRepository);
    }

    //get pricing by code

    @Test // not return value
    void testGetPricing_ValidProductCodeAndValidProductId() {
        String productCode = "123456";
        String productId = "123456";
        ProductIdResponse productIdResponse = new ProductIdResponse(productId);

        Pricing pricing = new Pricing();
        pricing.setProductId(productId);
        pricing.setInterestRate(new BigDecimal("0.2"));
        pricing.setMinDepositAmount(new BigDecimal("1000.00"));
        pricing.setMaxDepositAmount(new BigDecimal("100000.00"));
        pricing.setMinAllowedTerm(1);
        pricing.setMinAllowedTermType("YEAR");

        when(productRepository.getProductId(productCode)).thenReturn(productIdResponse); //specify mock to return for given input
        when(pricingRepository.findByProductId(productId)).thenReturn(pricing);

        PricingForProductResponse response = pricingService.getPricingByProductCode(productCode);

        assertEquals(new BigDecimal("0.2"), response.getInterestRate());
        assertEquals(new BigDecimal("1000.00"), response.getMinDepositAmount());
        assertEquals(new BigDecimal("100000.00"), response.getMaxDepositAmount());
        assertEquals("1_YEAR", response.getMinAllowedTerm());
    }

    @Test
    void testGetPricing_ValidProductCodeButInvalidProductId() {
        String productCode = "123451";
        ProductIdResponse productIdResponse = new ProductIdResponse(productCode);

        when(productRepository.getProductId(productCode)).thenReturn(productIdResponse);
        when(pricingRepository.findByProductId(productCode)).thenReturn(null);

        BadRequestException bre = assertThrows(BadRequestException.class,
                () -> pricingService.getPricingByProductCode(productCode)); //lambda code block run if it throw exception(capture exception)
        assertEquals(400, bre.getErrorId());
        assertEquals("Pricing for product code 123451 not found", bre.getErrorMessage());
        assertTrue(bre.getErrorDetails().isEmpty());
    }

    @Test
    void testGetPricing_InvalidProductCode() {
        String productCode = "12345";

        when(productRepository.getProductId(productCode)).thenReturn(null);

        BadRequestException bre = assertThrows(BadRequestException.class,
                () -> pricingService.getPricingByProductCode(productCode));
        assertEquals(400, bre.getErrorId());
        assertEquals("Product code 12345 not found", bre.getErrorMessage());
        assertTrue(bre.getErrorDetails().isEmpty());
    }

    // pricing validation

    @Test
    void testValidatePricing_CorrectDetails() {
        String productId = "1234567";
        Pricing pricing = new Pricing();
        pricing.setProductId(productId);
        pricing.setInterestRate(new BigDecimal("0.2"));
        pricing.setMinAllowedTerm(1);
        pricing.setMinAllowedTermType("YEAR");

        ValidatePricingRequest request = new ValidatePricingRequest(productId, new BigDecimal("0.2"), "1_YEAR");

        when(pricingRepository.findByProductId(productId)).thenReturn(pricing);

        ValidatePricingResponse response = pricingService.validatePricing(request);
        assertTrue(response.isValid());
        assertEquals("", response.getNotValidReason());
    }

    @Test
    void testValidatePricing_InvalidProductId() {
        String productId = "123456";
        ValidatePricingRequest request = new ValidatePricingRequest(productId, new BigDecimal("0.2"), "1_YEAR");

        when(pricingRepository.findByProductId(productId)).thenReturn(null);

        BadRequestException bre = assertThrows(BadRequestException.class,
                () -> pricingService.validatePricing(request));
        assertEquals(400, bre.getErrorId());
        assertEquals("Product id 123456 not found.", bre.getErrorMessage());
        assertTrue(bre.getErrorDetails().isEmpty());
    }

    @Test
    void testValidatePricing_ValidProductIdButInvalidInterestRate() {
        String productId = "1234567";
        Pricing pricing = new Pricing();
        pricing.setProductId(productId);
        pricing.setInterestRate(new BigDecimal("0.2"));
        pricing.setMinAllowedTerm(1);
        pricing.setMinAllowedTermType("YEAR");

        ValidatePricingRequest request = new ValidatePricingRequest(productId, new BigDecimal("0.3"), "1_YEAR");

        when(pricingRepository.findByProductId(productId)).thenReturn(pricing);

        ValidatePricingResponse response = pricingService.validatePricing(request);
        assertFalse(response.isValid()); //test past if false
        assertEquals("The interest rate is incorrect", response.getNotValidReason());
    }

    @Test
    void testValidatePricing_ValidProductIdButInvalidTerm() {
        String productId = "1234567";
        Pricing pricing = new Pricing();
        pricing.setProductId(productId);
        pricing.setInterestRate(new BigDecimal("0.2"));
        pricing.setMinAllowedTerm(1);
        pricing.setMinAllowedTermType("YEAR");

        ValidatePricingRequest request = new ValidatePricingRequest(productId, new BigDecimal("0.2"), "1_MONTH");

        when(pricingRepository.findByProductId(productId)).thenReturn(pricing);

        ValidatePricingResponse response = pricingService.validatePricing(request);
        assertFalse(response.isValid());
        assertEquals("The term is incorrect", response.getNotValidReason());
    }
}
