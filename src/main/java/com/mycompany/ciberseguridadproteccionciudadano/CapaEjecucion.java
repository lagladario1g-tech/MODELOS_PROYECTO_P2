/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciberseguridadproteccionciudadano;

import java.util.ArrayList;
import java.util.List;

public class CapaEjecucion {

    private String resultadoAccion;
    private double recompensaSistema;
    private List<String> historialAcciones;
    private String memoriaSistema;

    public CapaEjecucion() {
        this.historialAcciones = new ArrayList<>();
        this.recompensaSistema = 0.0;
    }

    public String verificarResultado(String accionEjecutada) {
        if (accionEjecutada != null && accionEjecutada.contains("BLOQUEO")) {
            this.resultadoAccion = "ÉXITO: Amenaza neutralizada correctamente";
        } else {
            this.resultadoAccion = "PARCIAL: Sistema en monitoreo, sin bloqueo activo";
        }
        System.out.println("[EJECUCIÓN] Resultado: " + resultadoAccion);
        return this.resultadoAccion;
    }

    public double calcularRecompensa(String resultadoAccion) {
        if (resultadoAccion.contains("ÉXITO")) {
            this.recompensaSistema = 10.0;
        } else if (resultadoAccion.contains("PARCIAL")) {
            this.recompensaSistema = 5.0;
        } else {
            this.recompensaSistema = -2.0;
        }
        System.out.println("[EJECUCIÓN] Recompensa calculada: " + recompensaSistema);
        return this.recompensaSistema;
    }

    public void registrarAccion(String accion, String resultado) {
        String registro = "ACCION: " + accion + " | RESULTADO: " + resultado;
        historialAcciones.add(registro);
        System.out.println("[EJECUCIÓN] Acción registrada: " + registro);
    }

    public String guardarMemoria(String accion, double recompensa) {
        this.memoriaSistema = "{ accion: '" + accion + "', recompensa: " + recompensa + " }";
        System.out.println("[EJECUCIÓN] Guardado en MongoDB: " + memoriaSistema);
        return this.memoriaSistema;
    }

    public double getRecompensaSistema() { return recompensaSistema; }
    public List<String> getHistorialAcciones() { return historialAcciones; }
    public String getMemoriaSistema() { return memoriaSistema; }
}
