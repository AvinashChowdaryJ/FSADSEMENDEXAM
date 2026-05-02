package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Shipment entity
 * Provides database operations for Shipment records
 */
@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, String> {

    /**
     * Find shipment by name
     * @param name the name of the shipment
     * @return Shipment if found, null otherwise
     */
    Shipment findByName(String name);

    /**
     * Find shipment by status
     * @param status the status of the shipment
     * @return List of shipments with the given status
     */
    Shipment findByStatus(String status);
}
