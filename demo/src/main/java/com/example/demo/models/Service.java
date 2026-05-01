package com.example.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDate;

@Entity
@Table(schema = "service")
@AllArgsConstructor
@NoArgsConstructor
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    @Column(name = "id")
    private Integer id;

    @NonNull
    @Column(name = "service_date")
    private LocalDate serviceDate;

    @NonNull
    @Column(name = "motor_oil_changed")
    private boolean isMotorOilChanged;

    @NonNull
    @Column(name = "oil_filter_changed")
    private boolean isOilFilterChanged;

    @NonNull
    @Column(name = "air_filter_changed")
    private boolean isAirFilterChanged;

    @NonNull
    @Column(name = "coupe_filter_changed")
    private boolean isCoupeFilterChanged;

    @NonNull
    @Column(name = "fuel_filter_changed")
    private boolean isFuelFilterChanged;

    @NonNull
    @Column(name = "current_vehicle_mileage")
    private Integer currentVehicleMileage;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    private Vehicle vehicle;

    @OneToOne(fetch = FetchType.EAGER)
    private ServicePartsSpecifics servicePartsSpecifics;
}
