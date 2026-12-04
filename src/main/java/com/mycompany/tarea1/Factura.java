package com.mycompany.tarea1;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private BigDecimal total;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "servicio_id")
    private Servicio servicio;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL)
    private List<Pago> pagos = new ArrayList<>();

    public Factura() {
    }

    public Factura(LocalDate fechaEmision, LocalDate fechaVencimiento,
                   BigDecimal total, String estado, Servicio servicio) {
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.total = total;
        this.estado = estado;
        this.servicio = servicio;
    }

    public Long getId() { return id; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fecha) { this.fechaEmision = fecha; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fecha) {
        this.fechaVencimiento = fecha;
    }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Servicio getServicio() { return servicio; }
    public void setServicio(Servicio servicio) { this.servicio = servicio; }
    public List<Pago> getPagos() { return pagos; }
}
