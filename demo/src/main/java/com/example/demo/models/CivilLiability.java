package com.example.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "civil_liability")
@AllArgsConstructor
@NoArgsConstructor
public class CivilLiability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    @Column(name = "id")
    private Integer id;

    @NonNull
    @Column(name = "bought_on")
    private LocalDate boughtOnDate;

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
