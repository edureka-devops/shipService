package com.medical.shipment;

public class Shipment {
    private String firstName;
    private String lastName;
    private String streetAddress;
    private String pinCode;
    private String shipmentDate;
    private String deliveryDate;
    private String trackingNumber;
    private double chargeAmount;

    // Constructors
    public Shipment(String firstName, String lastName, String streetAddress,
                    String pinCode, String shipmentDate, String deliveryDate,
                    String trackingNumber, double chargeAmount) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.streetAddress = streetAddress;
        this.pinCode = pinCode;
        this.shipmentDate = shipmentDate;
        this.deliveryDate = deliveryDate;
        this.trackingNumber = trackingNumber;
        this.chargeAmount = chargeAmount;
    }

    // Getters and Setters (generate in VS Code or write manually)
}
