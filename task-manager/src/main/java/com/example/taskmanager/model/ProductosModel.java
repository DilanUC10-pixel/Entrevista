package com.example.taskmanager.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table (name = "producto")
@Data
public class ProductosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_productos")
    @SequenceGenerator(name = "seq_productos", sequenceName = "seq_productos", allocationSize = 1)
    @Column(name = "IDPRODUCTO")
    private Integer IDPRODUCTO;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio")
    private BigDecimal precio;

    @Column(name = "cantidad")
    private Integer cantidad;

}
