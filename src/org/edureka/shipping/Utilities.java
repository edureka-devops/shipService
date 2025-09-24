package org.edureka.shipping;

import java.util.HashMap;
import java.util.Map;

public class Utilities {

    private static Map<Integer, Shipment> shipmentData = new HashMap<>();

    public static void addShipment(Shipment shipment) {
        shipmentData.put(shipment.getResourceId(), shipment);
        System.out.println("Shipment added in memory: " + shipment.getResourceId());
    }

    public static Shipment getShipment(int resourceId) {
        if (shipmentData.containsKey(resourceId)) {
            System.out.println("Shipment retrieved from memory: " + resourceId);
            return shipmentData.get(resourceId);
        }
        System.out.println("Shipment not found in memory: " + resourceId);
        return null;
    }

    public static boolean deleteShipment(int resourceId) {
        if (shipmentData.containsKey(resourceId)) {
            shipmentData.remove(resourceId);
            System.out.println("Shipment deleted from memory: " + resourceId);
            return true;
        }
        System.out.println("Shipment not found to delete: " + resourceId);
        return false;
    }
}
