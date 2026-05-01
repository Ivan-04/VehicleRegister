package com.example.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.List;

@Entity
@Table(schema = "cars")
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    @Column(name = "id")
    private Integer id;

    @NonNull
    @Column(name = "brand")
    private String brand;

    @NonNull
    @Column(name = "model")
    private String model;

    @NonNull
    @Column(name = "year")
    private Integer year;

    @NonNull
    @Column(name = "fuel")
    private String fuel;

    @NonNull
    @Column(name = "cubes")
    private Integer cubes;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Service> serviceList;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Vignette> vignettes;

    @OneToMany(fetch = FetchType.LAZY)
    private List<CivilLiability> civilLiabilityList;

}
