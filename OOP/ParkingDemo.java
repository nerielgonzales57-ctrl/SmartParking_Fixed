public class ParkingDemo {

    public static void main(String[] args) {
        Vehicle motorcycle = new Motorcycle("ABC-123");
        Vehicle car = new Car("XYZ-456");
        Vehicle truck = new Truck("TRK-789");

        Vehicle[] vehicles = { motorcycle, car, truck };

        for (Vehicle vehicle : vehicles) {
            vehicle.registerVehicle();

            System.out.println("Vehicle type: " + vehicle.getVehicleType());
            System.out.println("Required slot: " + vehicle.getRequiredSlotSize());

            Payment payment = new Payment(1, 0, 3, "Cash", "Pending");
            double fee = payment.calculateFee(vehicle);

            System.out.printf("Parking fee for %.1f hours: PHP %.2f%n",
                    payment.getHoursparked(), fee);
            System.out.println("--------------------------------");
        }
    }
}
