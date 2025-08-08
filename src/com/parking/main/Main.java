package com.parking.main;

import com.parking.models.*;
import com.parking.services.ParkingService;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingService parking = new ParkingService(5);

        Vehicle v1 = new FourWheeler("Yash", "MH12AB1234", "7260871715");
        Vehicle v2 = new Electric("ABC", "MH14XY5678", "9123456789");
        Vehicle v3 = new TwoWheeler("Amit", "DL08ZZ1234", "9988776655");

        parking.vehicleEntry(v1);
        parking.vehicleEntry(v2);
        parking.vehicleEntry(v3);

        Thread.sleep(2000);  // Simulate time passing

        parking.vehicleExit("MH12AB1234");

        parking.showParkedVehicles();
        parking.adminReport();
    }
}
