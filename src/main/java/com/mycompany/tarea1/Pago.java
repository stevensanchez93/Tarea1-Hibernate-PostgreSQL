package com.mycompany.tarea1;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaPago;
    private BigDecimal monto;
    private String metodoPago;

    @ManyToOne
    @JoinColumn(name = "factura_id")
    private Factura factura;

    public Pago() {
    }

    public Pago(LocalDate fechaPago, BigDecimal monto,
                String metodoPago, Factura factura) {
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.factura = factura;
    }

    public Long getId() { return id; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fecha) { this.fechaPago = fecha; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }
}
