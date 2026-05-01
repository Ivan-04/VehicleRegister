package com.example.demo.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;

@Entity
@Table(schema = "parts_for_service_specifics")
@AllArgsConstructor
@NoArgsConstructor
public class ServicePartsSpecifics {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    @Column(name = "id")
    private Integer id;

    @NonNull
    @OneToOne(fetch = FetchType.EAGER)
    private Service service;

    @Column(name = "motor_oil_specifics")
    private String motorOilSpecifics;

    @Column(name = "motor_oil_price")
    private BigDecimal motorOilPrice;

    @Column(name = "oil_filter_specifics")
    private BigDecimal oilFilterSpecifics;

    @Column(name = "oil_filter_price")
    private BigDecimal oilFilterPrice;

    @Column(name = "coupe_filter_specifics")
    private BigDecimal coupeFilterSpecifics;

    @Column(name = "coupe_filter_price")
    private BigDecimal coupeFilterPrice;

    @Column(name = "fuel_filter_specifics")
    private BigDecimal fuelFilterSpecifics;

    @Column(name = "fuel_filter_price")
    private BigDecimal fuelFilterPrice;

}
