package com.example.VehicleServiceManagment.controller;

import com.example.VehicleServiceManagment.model.Vehicle;
import com.example.VehicleServiceManagment.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")

public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    //  Get all vehicles serviced in a given year
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable int year) {
        return vehicleService.getVehiclesByYear(year);
    }

    //  Get only the vehicle type by service ID
    @GetMapping("/type/{serviceId}")
    public String getVehicleType(@PathVariable Long serviceId) {
        return vehicleService.getVehicleTypeByServiceId(serviceId);
    }

    //  Delete all vehicles serviced in a given year
    @DeleteMapping("/year/{year}")
    public String deleteVehiclesByYear(@PathVariable int year) {
        vehicleService.deleteVehiclesByYear(year);
        return "All vehicle records for year " + year + " have been deleted.";
    }



}
