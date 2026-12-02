
package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle
{
    private int batteryLevel;

    public ElectricGolfCart(int batteryLevel, String id,
                            String location, boolean available, Color color)
    {
        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    public int getBatteryLevel()
    {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel)
    {
        if (batteryLevel >= 0 && batteryLevel <= 100)
        {
            this.batteryLevel = batteryLevel;
        }
    }

    @Override
    public void checkOut()
    {
        if (isAvailable() && batteryLevel > 20)
        {
            setAvailable(false);
        }
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nBattery Level: " + batteryLevel;
    }
}
