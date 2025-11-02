package com.example.VehicleServiceManagment.service.impl;

import com.example.VehicleServiceManagment.model.Vehicle;
import com.example.VehicleServiceManagment.repository.VehicleRepository;
import com.example.VehicleServiceManagment.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService{

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public List<Vehicle> getVehiclesByYear(int year) {
        return vehicleRepository.findByServiceYear(year);
    }

    @Override
    public String getVehicleTypeByServiceId(Long serviceId) {
        return vehicleRepository.findVehicleTypeByServiceId(serviceId);
    }

    @Override
    public void deleteVehiclesByYear(int year) {
        //vehicleRepository.deleteByServiceYear(year);
        List<Vehicle> vehicles = vehicleRepository.findByServiceYear(year);
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found for this year");
        } else {
            vehicleRepository.deleteAll(vehicles);
            System.out.println("Older vehicles in relevant year are deleted");
        }
    }
}
