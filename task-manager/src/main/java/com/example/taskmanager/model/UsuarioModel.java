package com.example.taskmanager.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
public class UsuarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuarios")
    @SequenceGenerator(name = "seq_usuarios", sequenceName = "seq_usuarios", allocationSize = 1)
    @Column(name = "IDUSUARIO")
    private Integer idUsuario;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "APELLIDOPATERNO")
    private String apellidoPaterno;

    @Column(name = "APELLIDOMATERNO")
    private String apellidoMaterno;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "correo", unique = true)
    private String correo;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "FECHAREGISTRO", updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "contrasena")
    private String contrasena;

    @Column(name = "rol", nullable = false)
    private Integer rol = 0;
}