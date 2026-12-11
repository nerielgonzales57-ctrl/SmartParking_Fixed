public class Car extends Vehicle {

    public Car(String plateNumber) {
        super(plateNumber, "Car", "Medium");
    }

    @Override
    public double getHourlyRate() {
        return 50.00;
    }

    @Override
    public String getRequiredSlotSize() {
        return "Medium";
    }
}
