package com.food.fooddeliveryapp.order;

import org.springframework.stereotype.Component;

@Component
public class Order {
    public String oid;
    public String msg;

    public Order(){

    }

    public Order(String oid, String msg) {
        this.oid = oid;
        this.msg = msg;
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void orderDetails(){
        System.out.println("id : "+oid);
        System.out.println("Message : "+msg);
        System.out.println("Order placed.");
    }
}
