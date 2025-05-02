package com.medical.shipment;

public interface ShipmentInterface {
    void addShipment(Shipment shipment);
    void deleteShipment(String trackingNumber);
    Shipment getShipment(String trackingNumber);
}
