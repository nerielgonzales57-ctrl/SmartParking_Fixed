public class Truck extends Vehicle {

    public Truck(String plateNumber) {
        super(plateNumber, "Truck", "Large");
    }

    @Override
    public double getHourlyRate() {
        return 80.00;
    }

    @Override
    public String getRequiredSlotSize() {
        return "Large";
    }
}
