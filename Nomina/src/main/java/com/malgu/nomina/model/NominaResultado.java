package com.malgu.nomina.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NominaResultado implements Serializable {

    private final Empleado empleado;
    private final double salarioPorDias;
    private final double auxilioTransporte;
    private final double descuentoSalud;
    private final double descuentoPension;
    private final double totalDeducciones;
    private final double netoPagar;
    private final LocalDateTime fechaRegistro;
    private static final DateTimeFormatter FECHA_FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public NominaResultado(Empleado empleado, double salarioPorDias,
            double auxilioTransporte, double descuentoSalud, double descuentoPension,
            double netoPagar, LocalDateTime fechaRegistro) {
        this.empleado = empleado;
        this.salarioPorDias = salarioPorDias;
        this.auxilioTransporte = auxilioTransporte;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
        this.totalDeducciones = descuentoSalud + descuentoPension;
        this.netoPagar = netoPagar;
        this.fechaRegistro = fechaRegistro;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public String getNombre() {
        return empleado.getNombre();
    }

    public String getIdentificacion() {
        return empleado.getIdentificacion();
    }

    public double getSalarioBasico() {
        return empleado.getSalarioBasico();
    }

    public double getComision() {
        return empleado.getComision();
    }

    public int getDiasTrabajados() {
        return empleado.getDiasTrabajados();
    }

    public double getSalarioPorDias() {
        return salarioPorDias;
    }

    public double getAuxilioTransporte() {
        return auxilioTransporte;
    }

    public double getDescuentoSalud() {
        return descuentoSalud;
    }

    public double getDescuentoPension() {
        return descuentoPension;
    }

    public double getTotalDeducciones() {
        return totalDeducciones;
    }

    public double getNetoPagar() {
        return netoPagar;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public String getFechaRegistroTexto() {
        return fechaRegistro.format(FECHA_FORMATO);
    }
}
