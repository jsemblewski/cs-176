
package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle
{
    private LocalDate lastCheckUp;

    public MaintenanceTruck(LocalDate lastCheckUp, String id,
                            String location, boolean available, Color color)
    {
        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    public LocalDate getLastCheckUp()
    {
        return lastCheckUp;
    }

    public void setLastCheckUp(LocalDate lastCheckUp)
    {
        if (lastCheckUp != null)
        {
            this.lastCheckUp = lastCheckUp;
        }
    }

    @Override
    public void checkOut()
    {
        if (isAvailable() && lastCheckUp != null
                && lastCheckUp.isAfter(LocalDate.now().minusDays(10)))
        {
            setAvailable(false);
        }
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nLast Check Up: " + lastCheckUp;
    }
}
