package com.example.VehicleServiceManagment.service;

import com.example.VehicleServiceManagment.model.Vehicle;
import java.util.List;


public interface VehicleService {

    List<Vehicle> getVehiclesByYear(int year);
    String getVehicleTypeByServiceId(Long serviceId);
    void deleteVehiclesByYear(int year);
}
