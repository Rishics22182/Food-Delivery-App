package com.food.fooddeliveryapp.delivery;

public class DeliveryPartner {

    private String partnerName;

    public DeliveryPartner() {
    }

    public DeliveryPartner(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public void deliverOrder() {
        System.out.println("Delivery Partner: " + partnerName);
        System.out.println("Delivery partner is delivering");
    }
}