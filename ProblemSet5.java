
package edu.monmouth.problemset5;

import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.Color;
import edu.monmouth.campusvehicle.ElectricGolfCart;
import edu.monmouth.campusvehicle.MaintenanceTruck;

import java.time.LocalDate;

public class ProblemSet5
{
    public static void main(String[] args)
    {
        // declare an array of references to CampusVehicles
        // allocate memory to store 6 references to CampusVehicles
        CampusVehicle[] vehicles = new CampusVehicle[6];

        // verify the Color values used here match yours
        ElectricGolfCart golfCart1 = new ElectricGolfCart(90, "muGolf Cart 1", "University Bluffs", true, Color.black);

        ElectricGolfCart golfCart2 = new ElectricGolfCart(80, "muGolf Cart 2", "Library", true, Color.green);

        ElectricGolfCart golfCart3 = new ElectricGolfCart(15, "muGolf Cart 3", "Library", true, Color.green);

        MaintenanceTruck maintenanceTruck1 = new MaintenanceTruck(LocalDate.now(), "muTruck 1", "Laurel Hall", true, Color.white);

        MaintenanceTruck maintenanceTruck2 = new MaintenanceTruck(LocalDate.of(2026, 9, 1), "muTruck 2", "Laurel Hall", true, Color.white);

        MaintenanceTruck maintenanceTruck3 = new MaintenanceTruck(LocalDate.of(2026, 11, 9), "muTruck 3", "Laurel Hall", true, Color.white);

        // populate the array with the above CampusVehicles
        vehicles[0] = golfCart1;
        vehicles[1] = golfCart2;
        vehicles[2] = golfCart3;
        vehicles[3] = maintenanceTruck1;
        vehicles[4] = maintenanceTruck2;
        vehicles[5] = maintenanceTruck3;

        // use a looping construct to print each CampusVehicle in the array
        for (int i = 0; i < vehicles.length; i++)
        {
            System.out.println(vehicles[i]);
            System.out.println();
        }

        // invoke each CampusVehicle's checkout()
        // after checking out determine if each CampusVehicle is available
        for (int i = 0; i < vehicles.length; i++)
        {
            vehicles[i].checkOut();

            System.out.println("Available: " + vehicles[i].isAvailable());

            // if still available:
            if (vehicles[i].isAvailable())
            {
                // determine type of CampusVehicle
                if (vehicles[i] instanceof MaintenanceTruck)
                {
                    // for MaintenanceTruck setLastCheckUp to today
                    ((MaintenanceTruck) vehicles[i]).setLastCheckUp(LocalDate.now());
                }
                else if (vehicles[i] instanceof ElectricGolfCart)
                {
                    // for ElectricGolfCart setBatteryLevel to 90
                    ((ElectricGolfCart) vehicles[i]).setBatteryLevel(90);
                }

                // checkOut() again
                vehicles[i].checkOut();

                // determine if CampusVehicle is available
                System.out.println("Available after second checkout: " + vehicles[i].isAvailable());
            }

            System.out.println();
        }
    }
}
