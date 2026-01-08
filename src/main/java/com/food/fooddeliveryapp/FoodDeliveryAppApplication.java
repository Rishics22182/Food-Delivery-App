package com.food.fooddeliveryapp;

import com.food.fooddeliveryapp.delivery.DeliveryPartner;
import com.food.fooddeliveryapp.order.Order;
import com.food.fooddeliveryapp.restaurant.Restaurant;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class FoodDeliveryAppApplication {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Order order = context.getBean("order", Order.class);
        Restaurant restaurant = context.getBean(Restaurant.class);
        DeliveryPartner partner = context.getBean(DeliveryPartner.class);
        restaurant.setRestName("FoodApp Restaurant");
        restaurant.setConform(true);
        order.orderDetails();
        restaurant.acceptOrder();
        partner.deliverOrder();
    }

}
