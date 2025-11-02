package com.example.VehicleServiceManagment.repository;
import com.example.VehicleServiceManagment.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    //  Find all vehicles serviced in a given year
    List<Vehicle> findByServiceYear(int serviceYear);

    //  Find only the vehicle type by service ID
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(Long serviceId);

    //  Delete all vehicles serviced in a specific year
    void deleteByServiceYear(int serviceYear);
}
