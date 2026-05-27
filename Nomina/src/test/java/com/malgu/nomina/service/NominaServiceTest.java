package com.malgu.nomina.service;

import com.malgu.nomina.model.Empleado;
import com.malgu.nomina.model.NominaResultado;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NominaServiceTest {

    private final NominaService service = new NominaService();

    @Test
    void calculaNominaConAuxilioYComision() {
        Empleado empleado = new Empleado("Camila", "1001", 2_000_000.0, 80_000.0, 15);

        NominaResultado resultado = service.calcular(empleado);

        assertEquals(1_000_000.0, resultado.getSalarioPorDias());
        assertEquals(40_000.0, resultado.getDescuentoSalud());
        assertEquals(40_000.0, resultado.getDescuentoPension());
        assertEquals(162_000.0, resultado.getAuxilioTransporte());
        assertEquals(1_162_000.0, resultado.getNetoPagar());
    }

    @Test
    void calculaNominaSinAuxilioCuandoSuperaTope() {
        Empleado empleado = new Empleado("Andres", "1002", 3_000_000.0, 100_000.0, 15);

        NominaResultado resultado = service.calcular(empleado);

        assertEquals(1_500_000.0, resultado.getSalarioPorDias());
        assertEquals(0.0, resultado.getAuxilioTransporte());
        assertEquals(1_480_000.0, resultado.getNetoPagar());
    }

    @Test
    void rechazaDiasFueraDeRango() {
        Empleado empleado = new Empleado("Laura", "1003", 1_800_000.0, 0.0, 31);

        assertThrows(IllegalArgumentException.class, () -> service.calcular(empleado));
    }
}
