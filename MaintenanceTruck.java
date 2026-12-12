package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {

    private LocalDate lastCheckUp;

    public MaintenanceTruck(LocalDate lastCheckUp, String id,
                           String location, boolean available, Color color)
            throws CampusVehicleException {

        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }

    public void setLastCheckUp(LocalDate lastCheckUp)
            throws CampusVehicleException {

        if (lastCheckUp == null) {
            throw new CampusVehicleException(
                    "Invalid maintenance date. Date cannot be null.");
        }

        if (lastCheckUp.isAfter(LocalDate.now())) {
            throw new CampusVehicleException(
                    "Invalid maintenance date. Date cannot be in the future.");
        }

        this.lastCheckUp = lastCheckUp;
    }

    @Override
    public void checkOut() throws CampusVehicleException {

        if (!isAvailable()) {
            throw new CampusVehicleException(
                    "Checkout failed. This maintenance truck is currently unavailable.");
        }

        if (lastCheckUp.isBefore(LocalDate.now().minusDays(10))) {
            throw new CampusVehicleException(
                    "Checkout failed. The truck requires a maintenance checkup.");
        }

        setAvailable(false);
    }

    @Override
    public String toString() {

        return super.toString() + "\nLast Check Up: " + lastCheckUp;
    }
}

