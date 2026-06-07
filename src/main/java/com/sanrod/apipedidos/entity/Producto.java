package com.sanrod.apipedidos.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name ="unidad_id", length = 3, nullable = false)
    private String unidadId;


    @Column(length = 50, nullable = true)
    private String codigo;

    @Column(length = 70, nullable = false)
    private String nombre;

    @Column(name = "precio_unitario", precision = 8, scale = 2, nullable = false)
    private BigDecimal precioUnitario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="unidad_id", referencedColumnName = "id", insertable = false, updatable = false)
    @JsonIgnore
    private Unidad unidad;
}
