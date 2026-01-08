package com.food.fooddeliveryapp.restaurant;
import com.food.fooddeliveryapp.order.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    private String restName;
    private boolean isConform;

    @Autowired
    private Order order;


    public void setRestName(String restName) {
        this.restName = restName;
    }

    public void setConform(boolean conform) {
        isConform = conform;
    }

    public void setOrder(Order order) {
        this.order = order;
    }


    public void acceptOrder() {
        System.out.println("Restaurant name: " + restName);
        System.out.println("Is Confirm: " + isConform);
        System.out.println("Restaurant accepted the order");
    }

    public void acceptAndShowOrder() {
        order.orderDetails();
        System.out.println("Restaurant accepted the order");
    }

}
