package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Shipment operations
 * Contains business logic for adding, updating, and retrieving shipments
 */
@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    /**
     * Add a new shipment
     * @param shipment the shipment to be added
     * @return the saved shipment
     * @throws IllegalArgumentException if shipmentId is null or empty
     */
    public Shipment addShipment(Shipment shipment) {
        // Validate that shipment ID is provided and not null
        if (shipment.getShipmentId() == null || shipment.getShipmentId().trim().isEmpty()) {
            throw new IllegalArgumentException("Shipment ID must be provided and cannot be null or empty");
        }

        // Check if shipment with same ID already exists
        if (shipmentRepository.existsById(shipment.getShipmentId())) {
            throw new IllegalArgumentException("Shipment with ID " + shipment.getShipmentId() + " already exists");
        }

        return shipmentRepository.save(shipment);
    }

    /**
     * Update an existing shipment
     * @param shipmentId the ID of the shipment to update
     * @param shipment the updated shipment data
     * @return the updated shipment
     * @throws IllegalArgumentException if shipment not found
     */
    public Shipment updateShipment(String shipmentId, Shipment shipment) {
        Optional<Shipment> existingShipment = shipmentRepository.findById(shipmentId);

        if (existingShipment.isEmpty()) {
            throw new IllegalArgumentException("Shipment with ID " + shipmentId + " not found");
        }

        Shipment shipmentToUpdate = existingShipment.get();

        // Update fields if provided
        if (shipment.getName() != null) {
            shipmentToUpdate.setName(shipment.getName());
        }
        if (shipment.getDate() != null) {
            shipmentToUpdate.setDate(shipment.getDate());
        }
        if (shipment.getStatus() != null) {
            shipmentToUpdate.setStatus(shipment.getStatus());
        }
        if (shipment.getRecipientName() != null) {
            shipmentToUpdate.setRecipientName(shipment.getRecipientName());
        }
        if (shipment.getShippingAddress() != null) {
            shipmentToUpdate.setShippingAddress(shipment.getShippingAddress());
        }
        if (shipment.getContactNumber() != null) {
            shipmentToUpdate.setContactNumber(shipment.getContactNumber());
        }
        if (shipment.getWeight() != null) {
            shipmentToUpdate.setWeight(shipment.getWeight());
        }
        if (shipment.getCost() != null) {
            shipmentToUpdate.setCost(shipment.getCost());
        }
        if (shipment.getNotes() != null) {
            shipmentToUpdate.setNotes(shipment.getNotes());
        }
        if (shipment.getTrackingNumber() != null) {
            shipmentToUpdate.setTrackingNumber(shipment.getTrackingNumber());
        }

        return shipmentRepository.save(shipmentToUpdate);
    }

    /**
     * Get shipment by ID
     * @param shipmentId the ID of the shipment
     * @return the shipment if found
     */
    public Optional<Shipment> getShipmentById(String shipmentId) {
        return shipmentRepository.findById(shipmentId);
    }

    /**
     * Get all shipments
     * @return list of all shipments
     */
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    /**
     * Delete a shipment by ID
     * @param shipmentId the ID of the shipment to delete
     * @throws IllegalArgumentException if shipment not found
     */
    public void deleteShipment(String shipmentId) {
        if (!shipmentRepository.existsById(shipmentId)) {
            throw new IllegalArgumentException("Shipment with ID " + shipmentId + " not found");
        }
        shipmentRepository.deleteById(shipmentId);
    }
}
