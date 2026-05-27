package com.malgu.nomina.service;

import com.malgu.nomina.model.Empleado;
import com.malgu.nomina.model.NominaResultado;
import java.io.Serializable;
import java.time.LocalDateTime;

public class NominaService implements Serializable {

    public static final double AUXILIO_TRANSPORTE = 162000.0;
    public static final double TOPE_AUXILIO_TRANSPORTE = 2600000.0;
    public static final double PORCENTAJE_SALUD = 0.04;
    public static final double PORCENTAJE_PENSION = 0.04;
    public static final int DIAS_BASE_MES = 30;

    public NominaResultado calcular(Empleado empleado) {
        validar(empleado);

        double salarioBasico = empleado.getSalarioBasico();
        double comision = empleado.getComision() == null ? 0.0 : empleado.getComision();
        int diasTrabajados = empleado.getDiasTrabajados();

        double salarioPorDias = salarioBasico / DIAS_BASE_MES * diasTrabajados;
        double salud = salarioPorDias * PORCENTAJE_SALUD;
        double pension = salarioPorDias * PORCENTAJE_PENSION;
        double auxilio = salarioBasico <= TOPE_AUXILIO_TRANSPORTE
                ? AUXILIO_TRANSPORTE
                : 0.0;
        double neto = salarioPorDias + auxilio + comision - salud - pension;

        Empleado normalizado = new Empleado(
                empleado.getNombre().trim(),
                empleado.getIdentificacion().trim(),
                salarioBasico,
                comision,
                diasTrabajados);

        return new NominaResultado(
                normalizado,
                salarioPorDias,
                auxilio,
                salud,
                pension,
                neto,
                LocalDateTime.now());
    }

    private void validar(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado es obligatorio.");
        }
        if (estaVacio(empleado.getNombre())) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (estaVacio(empleado.getIdentificacion())) {
            throw new IllegalArgumentException("La identificacion es obligatoria.");
        }
        if (empleado.getSalarioBasico() == null || empleado.getSalarioBasico() <= 0) {
            throw new IllegalArgumentException("El salario basico debe ser mayor que cero.");
        }
        if (empleado.getComision() != null && empleado.getComision() < 0) {
            throw new IllegalArgumentException("La comision no puede ser negativa.");
        }
        if (empleado.getDiasTrabajados() == null
                || empleado.getDiasTrabajados() < 1
                || empleado.getDiasTrabajados() > DIAS_BASE_MES) {
            throw new IllegalArgumentException("Los dias trabajados deben estar entre 1 y 30.");
        }
    }

    private boolean estaVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
