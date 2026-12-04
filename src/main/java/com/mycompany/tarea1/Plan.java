package com.mycompany.tarea1;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planes")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private BigDecimal precioMensual;
    private int gigas;
    private int minutos;

    @OneToMany(mappedBy = "plan")
    private List<Servicio> servicios = new ArrayList<>();

    public Plan() {
    }

    public Plan(String nombre, BigDecimal precioMensual,
                int gigas, int minutos) {
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.gigas = gigas;
        this.minutos = minutos;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecioMensual() { return precioMensual; }
    public void setPrecioMensual(BigDecimal precioMensual) {
        this.precioMensual = precioMensual;
    }
    public int getGigas() { return gigas; }
    public void setGigas(int gigas) { this.gigas = gigas; }
    public int getMinutos() { return minutos; }
    public void setMinutos(int minutos) { this.minutos = minutos; }

    @Override
    public String toString() {
        return "Plan{id=" + id + ", nombre='" + nombre
                + "', precio=" + precioMensual + "}";
    }
}
