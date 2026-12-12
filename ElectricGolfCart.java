package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {

    private int batteryLevel;

    public ElectricGolfCart(int batteryLevel, String id,
                            String location, boolean available, Color color)
            throws CampusVehicleException {

        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel)
            throws CampusVehicleException {

        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            throw new CampusVehicleException(
                    "Invalid battery level. Battery level must be between 0 and 100.");
        }
    }

    @Override
    public void checkOut() throws CampusVehicleException {

        if (!isAvailable()) {
            throw new CampusVehicleException(
                    "Checkout failed. This golf cart is currently unavailable.");
        }

        if (batteryLevel <= 20) {
            throw new CampusVehicleException(
                    "Checkout failed. Insufficient battery level. Battery must be above 20%.");
        }

        setAvailable(false);
    }

    @Override
    public String toString() {

        return super.toString() + "\nBattery Level: " + batteryLevel;
    }
}
