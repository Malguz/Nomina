package com.malgu.nomina.web;

import com.malgu.nomina.model.Empleado;
import com.malgu.nomina.model.NominaResultado;
import com.malgu.nomina.service.NominaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Named("nominaBean")
@SessionScoped
public class NominaBean implements Serializable {

    private final NominaService nominaService = new NominaService();
    private final List<NominaResultado> registros = new ArrayList<>();

    private Empleado formulario = new Empleado();
    private NominaResultado resultadoActual;

    public String calcular() {
        try {
            resultadoActual = nominaService.calcular(formulario);
            registros.add(resultadoActual);
            formulario = new Empleado();
            return "resultado?faces-redirect=true";
        } catch (IllegalArgumentException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage(), null));
            return null;
        }
    }

    public String nuevo() {
        formulario = new Empleado();
        return "index?faces-redirect=true";
    }

    public String verLista() {
        return "lista?faces-redirect=true";
    }

    public String limpiarHistorial() {
        registros.clear();
        resultadoActual = null;
        return "index?faces-redirect=true";
    }

    public Empleado getFormulario() {
        return formulario;
    }

    public void setFormulario(Empleado formulario) {
        this.formulario = formulario;
    }

    public NominaResultado getResultadoActual() {
        return resultadoActual;
    }

    public List<NominaResultado> getRegistros() {
        List<NominaResultado> copia = new ArrayList<>(registros);
        Collections.reverse(copia);
        return copia;
    }

    public int getTotalRegistros() {
        return registros.size();
    }

    public boolean isTieneResultado() {
        return resultadoActual != null;
    }

    public boolean isTieneRegistros() {
        return !registros.isEmpty();
    }

    public double getTotalNomina() {
        return registros.stream()
                .mapToDouble(NominaResultado::getNetoPagar)
                .sum();
    }
}
