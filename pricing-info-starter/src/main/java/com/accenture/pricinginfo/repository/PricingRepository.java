package com.accenture.pricinginfo.repository;

import com.accenture.pricinginfo.model.entity.Pricing;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//used by service to fetch pricing data
@Repository
public interface PricingRepository extends JpaRepository<Pricing, String> {
    Pricing findByProductId(String productId);
}
