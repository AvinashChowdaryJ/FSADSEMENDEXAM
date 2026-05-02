package com.klef.fsad.exam.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Shipment Entity Class
 * Represents a shipment record in the database
 */
@Entity
@Table(name = "shipment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shipment {

    /**
     * Shipment ID - Manually provided by user, cannot be null
     */
    @Id
    @Column(nullable = false, unique = true, length = 50)
    private String shipmentId;

    /**
     * Name of the shipment (e.g., Order Name, Consignment Name)
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Date of shipment
     */
    @Column(nullable = false)
    private LocalDate date;

    /**
     * Status of the shipment (e.g., PENDING, IN_TRANSIT, DELIVERED, CANCELLED)
     */
    @Column(nullable = false, length = 50)
    private String status;

    /**
     * Recipient's name
     */
    @Column(nullable = false, length = 100)
    private String recipientName;

    /**
     * Shipping address
     */
    @Column(nullable = false, length = 255)
    private String shippingAddress;

    /**
     * Contact number
     */
    @Column(nullable = false, length = 20)
    private String contactNumber;

    /**
     * Weight of shipment in kg
     */
    @Column
    private Double weight;

    /**
     * Cost of shipment
     */
    @Column
    private Double cost;

    /**
     * Notes/Comments about the shipment
     */
    @Column(length = 500)
    private String notes;

    /**
     * Tracking number
     */
    @Column(length = 100)
    private String trackingNumber;
}
