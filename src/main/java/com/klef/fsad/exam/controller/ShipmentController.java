package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for Shipment Management
 * Handles HTTP requests for shipment operations
 */
@RestController
@RequestMapping("/api/shipments")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    /**
     * POST endpoint to add a new shipment
     * URL: POST /api/shipments
     * 
     * @param shipment the shipment object to be added
     * @return ResponseEntity with the created shipment
     */
    @PostMapping
    public ResponseEntity<?> addShipment(@RequestBody Shipment shipment) {
        try {
            // Validate that shipmentId is provided
            if (shipment.getShipmentId() == null || shipment.getShipmentId().trim().isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Shipment ID is required and cannot be null");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
            }

            Shipment savedShipment = shipmentService.addShipment(shipment);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Shipment added successfully");
            response.put("data", savedShipment);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error adding shipment: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * PUT endpoint to update an existing shipment
     * URL: PUT /api/shipments/{shipmentId}
     * 
     * @param shipmentId the ID of the shipment to update
     * @param shipment the updated shipment data
     * @return ResponseEntity with the updated shipment
     */
    @PutMapping("/{shipmentId}")
    public ResponseEntity<?> updateShipment(
            @PathVariable String shipmentId,
            @RequestBody Shipment shipment) {
        try {
            Shipment updatedShipment = shipmentService.updateShipment(shipmentId, shipment);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Shipment updated successfully");
            response.put("data", updatedShipment);

            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error updating shipment: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * GET endpoint to retrieve a shipment by ID
     * URL: GET /api/shipments/{shipmentId}
     * 
     * @param shipmentId the ID of the shipment to retrieve
     * @return ResponseEntity with the shipment
     */
    @GetMapping("/{shipmentId}")
    public ResponseEntity<?> getShipmentById(@PathVariable String shipmentId) {
        try {
            Optional<Shipment> shipment = shipmentService.getShipmentById(shipmentId);

            if (shipment.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", shipment.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Shipment with ID " + shipmentId + " not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error retrieving shipment: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * GET endpoint to retrieve all shipments
     * URL: GET /api/shipments
     * 
     * @return ResponseEntity with list of all shipments
     */
    @GetMapping
    public ResponseEntity<?> getAllShipments() {
        try {
            List<Shipment> shipments = shipmentService.getAllShipments();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("count", shipments.size());
            response.put("data", shipments);

            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error retrieving shipments: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * DELETE endpoint to delete a shipment by ID
     * URL: DELETE /api/shipments/{shipmentId}
     * 
     * @param shipmentId the ID of the shipment to delete
     * @return ResponseEntity with success message
     */
    @DeleteMapping("/{shipmentId}")
    public ResponseEntity<?> deleteShipment(@PathVariable String shipmentId) {
        try {
            shipmentService.deleteShipment(shipmentId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Shipment deleted successfully");

            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error deleting shipment: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
