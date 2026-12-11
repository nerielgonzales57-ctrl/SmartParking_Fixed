public class Motorcycle extends Vehicle {

    public Motorcycle(String plateNumber) {
        super(plateNumber, "Motorcycle", "Small");
    }

    @Override
    public double getHourlyRate() {
        return 20.00;
    }

    @Override
    public String getRequiredSlotSize() {
        return "Small";
    }
}
