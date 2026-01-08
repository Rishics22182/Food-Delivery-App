package com.food.fooddeliveryapp.config;

import com.food.fooddeliveryapp.delivery.DeliveryPartner;
import com.food.fooddeliveryapp.restaurant.Restaurant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public DeliveryPartner deliveryPartner() {
        DeliveryPartner partner = new DeliveryPartner();
        partner.setPartnerName("Fast Delivery Partner");
        return partner;
    }
}
