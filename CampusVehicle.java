package edu.monmouth.campusvehicle;

public class CampusVehicle {

    private String id;
    private String location;
    private Color color;
    private boolean available;

    public CampusVehicle() throws CampusVehicleException {
        setId(CampusVehicleConstants.DEFAULT_ID);
        setLocation(CampusVehicleConstants.DEFAULT_LOCATION);
        setAvailable(CampusVehicleConstants.DEFAULT_AVAILABLE);
        setColor(CampusVehicleConstants.DEFAULT_COLOR);
    }

    public CampusVehicle(String id, String location, boolean available)
            throws CampusVehicleException {
        this(id, location, available, CampusVehicleConstants.DEFAULT_COLOR);
    }

    public CampusVehicle(String id, String location,
                         boolean available, Color color)
            throws CampusVehicleException {

        setId(id);
        setLocation(location);
        setAvailable(available);
        setColor(color);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) throws CampusVehicleException {

        if (id == null
                || id.length() < CampusVehicleConstants.MIN_ID_LENGTH
                || id.length() > CampusVehicleConstants.MAX_ID_LENGTH
                || !id.toUpperCase().startsWith(CampusVehicleConstants.ID_PREFIX)) {

            throw new CampusVehicleException(
                    "Invalid vehicle ID. ID must start with MU and contain between "
                    + CampusVehicleConstants.MIN_ID_LENGTH + " and "
                    + CampusVehicleConstants.MAX_ID_LENGTH + " characters.");

        } else {
            this.id = id.toLowerCase();
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) throws CampusVehicleException {

        boolean valid = false;

        if (location != null) {

            for (String validLocation : CampusVehicleConstants.VALID_LOCATIONS) {

                if (location.equalsIgnoreCase(validLocation)) {
                    valid = true;
                    break;
                }
            }
        }

        if (valid) {
            this.location = location.toLowerCase();
        } else {
            throw new CampusVehicleException(
                    "Invalid vehicle location. The specified location is not a valid campus location.");
        }
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {

        if (color == null) {
            this.color = CampusVehicleConstants.DEFAULT_COLOR;
        } else {
            this.color = color;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void checkOut() throws CampusVehicleException {

        if (available) {
            available = false;
        } else {
            throw new CampusVehicleException(
                    "Checkout failed. This vehicle is currently unavailable.");
        }
    }

    public void returnVehicle() {
        available = true;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + "\nLocation: " + location
                + "\nColor: " + color
                + "\nAvailable: " + available;
    }
}
