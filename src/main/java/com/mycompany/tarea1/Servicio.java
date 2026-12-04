package com.mycompany.tarea1;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "servicios")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String tipo;
    private String estado;
    private LocalDate fechaContratacion;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL)
    private List<Factura> facturas = new ArrayList<>();

    public Servicio() {
    }

    public Servicio(String numero, String tipo, String estado,
                    LocalDate fechaContratacion,
                    Cliente cliente, Plan plan) {
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
        this.fechaContratacion = fechaContratacion;
        this.cliente = cliente;
        this.plan = plan;
    }

    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fecha) {
        this.fechaContratacion = fecha;
    }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Plan getPlan() { return plan; }
    public void setPlan(Plan plan) { this.plan = plan; }
    public List<Factura> getFacturas() { return facturas; }
}
