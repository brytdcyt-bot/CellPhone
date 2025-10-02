package com.pluralsight;

public class CellPhone {
    private String ownerName;
    private String phoneNumber;
    private String model;
    private String carrier;
    private String color;

    public CellPhone() {
    }

    public CellPhone(String ownerName, String phoneNumber, String model, String carrier, String color) {
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.model = model;
        this.carrier = carrier;
        this.color = color;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void dial(String phoneNumber) {
        System.out.println("Dialing phone number " + phoneNumber);
    }

    public void dial(CellPhone phone) {
        System.out.println(ownerName + "'s phone is calling " + phone.getPhoneNumber());
    }
}