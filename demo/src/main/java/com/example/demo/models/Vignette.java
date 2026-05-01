package com.example.demo.models;

import com.example.demo.models.enums.VignetteType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "vignette")
@AllArgsConstructor
@NoArgsConstructor
public class Vignette {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    @Column(name = "id")
    private Integer id;

    @Enumerated(EnumType.STRING)
    @NonNull
    @Column(name = "vignette_type")
    private VignetteType vignetteType;

    @NonNull
    @Column(name = "bought_on")
    private LocalDate boughtOn;

    @NonNull
    @Column(name = "valid_from")
    private LocalDate validFrom;

    @NonNull
    @Column(name = "valid_to")
    private LocalDate validTo;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    private Vehicle vehicle;

    @NonNull
    @Column(name = "price")
    private BigDecimal price;
}
