package com.malgu.nomina.model;

import java.io.Serializable;
import java.util.Objects;

public class Empleado implements Serializable {

    private String nombre;
    private String identificacion;
    private Double salarioBasico;
    private Double comision;
    private Integer diasTrabajados;

    public Empleado() {
    }

    public Empleado(String nombre, String identificacion, Double salarioBasico,
            Double comision, Integer diasTrabajados) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.salarioBasico = salarioBasico;
        this.comision = comision;
        this.diasTrabajados = diasTrabajados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public Double getSalarioBasico() {
        return salarioBasico;
    }

    public void setSalarioBasico(Double salarioBasico) {
        this.salarioBasico = salarioBasico;
    }

    public Double getComision() {
        return comision;
    }

    public void setComision(Double comision) {
        this.comision = comision;
    }

    public Integer getDiasTrabajados() {
        return diasTrabajados;
    }

    public void setDiasTrabajados(Integer diasTrabajados) {
        this.diasTrabajados = diasTrabajados;
    }

    public Empleado copia() {
        return new Empleado(nombre, identificacion, salarioBasico, comision, diasTrabajados);
    }

    @Override
    public String toString() {
        return "Empleado{"
                + "nombre='" + nombre + '\''
                + ", identificacion='" + identificacion + '\''
                + ", salarioBasico=" + salarioBasico
                + ", comision=" + comision
                + ", diasTrabajados=" + diasTrabajados
                + '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, identificacion, salarioBasico, comision, diasTrabajados);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Empleado other)) {
            return false;
        }
        return Objects.equals(salarioBasico, other.salarioBasico)
                && Objects.equals(comision, other.comision)
                && Objects.equals(diasTrabajados, other.diasTrabajados)
                && Objects.equals(nombre, other.nombre)
                && Objects.equals(identificacion, other.identificacion);
    }
}
