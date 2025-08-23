package org.edureka.shipping;

public class ShipmentServiceTest {

    public static void main(String[] args) {
        ShipmentServiceImpl service = new ShipmentServiceImpl();

        Shipment shipment1 = new Shipment(Utilities.generateResourceId(), "O1001");
        shipment1.setFirstName("John");
        shipment1.setLastName("Doe");
        shipment1.setStreetAddress("123 Main St");
        shipment1.setPinCode("12345");
        shipment1.setShipmentLocation(Constants.DEFAULT_LOCATION);
        shipment1.setTrackingNumber(Utilities.generateTrackingNumber());
        shipment1.setShipmentDate(Utilities.getCurrentDate());

        System.out.println("Added shipment: " + service.addShipment(shipment1));

        Shipment retrieved = service.getShipment(shipment1.getResourceId());
        System.out.println("Retrieved shipment first name: " + retrieved.getFirstName());

        System.out.println("Deleted shipment: " + service.deleteShipment(shipment1.getResourceId()));

        Shipment missing = service.getShipment(shipment1.getResourceId());
        System.out.println("Shipment exists after deletion: " + (missing != null));
    }
}
