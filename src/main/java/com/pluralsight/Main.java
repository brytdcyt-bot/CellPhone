package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        CellPhone cellPhone1 = new CellPhone();
        cellPhone1.setOwnerName("Bryan");
        cellPhone1.setPhoneNumber("845-721-3413");
        cellPhone1.setModel("Moto G Play 2024");
        cellPhone1.setCarrier("Motorola");
        cellPhone1.setColor("Black");

        CellPhone cellPhone2 = new CellPhone();
        cellPhone2.setOwnerName("Alex Carter");
        cellPhone2.setPhoneNumber("855-555-2222");
        cellPhone2.setModel("Samsung Galaxy S24");
        cellPhone2.setCarrier("AT&T");
        cellPhone2.setColor("Blue");

        display(cellPhone1);
        display(cellPhone2);

        CellPhone cellPhone3 = new CellPhone("Maria Lopez", "855-555-3333", "Google Pixel 9", "T-Mobile", "White");

        display(cellPhone3);

        cellPhone1.dial(cellPhone3);
        cellPhone3.dial(cellPhone2);
    }

    public static void display(CellPhone cellPhone) {
        System.out.println("Owner: " + cellPhone.getOwnerName());
        System.out.println("Number: " + cellPhone.getPhoneNumber());
        System.out.println("Model: " + cellPhone.getModel());
        System.out.println("Carrier: " + cellPhone.getCarrier());
        System.out.println("Color: " + cellPhone.getColor());
        System.out.println("---------------------------");
    }
}