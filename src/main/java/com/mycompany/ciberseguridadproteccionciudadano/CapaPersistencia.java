/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciberseguridadproteccionciudadano;

import java.util.ArrayList;
import java.util.List;

public class CapaPersistencia {

    private List<String> datosAprendizaje;
    private List<String> historialEventos;
    private String conocimientoPrevio;
    private double recompensaAcumulada;

    public CapaPersistencia() {
        this.datosAprendizaje = new ArrayList<>();
        this.historialEventos = new ArrayList<>();
        this.recompensaAcumulada = 0.0;
    }

    public void actualizarAprendizaje(String memoriaSistema, double recompensa) {
        datosAprendizaje.add(memoriaSistema);
        recompensaAcumulada += recompensa;
        System.out.println("[PERSISTENCIA] Aprendizaje actualizado. Recompensa acumulada: " + recompensaAcumulada);
    }

    public List<String> cargarHistorialEventos() {
        historialEventos.add("EVENTO_001: Intrusión detectada - Bloqueada - Recompensa: 10.0");
        historialEventos.add("EVENTO_002: Tráfico anómalo - Monitoreado - Recompensa: 5.0");
        historialEventos.add("EVENTO_003: Acceso sospechoso - Bloqueado - Recompensa: 10.0");
        System.out.println("[PERSISTENCIA] Historial cargado: " + historialEventos.size() + " eventos.");
        return this.historialEventos;
    }

    public void mostrarHistorialEvento(List<String> historial) {
        System.out.println("[PERSISTENCIA] === HISTORIAL DE INCIDENTES DEL CIUDADANO ===");
        for (int i = 0; i < historial.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + historial.get(i));
        }
        System.out.println("[PERSISTENCIA] Total de eventos: " + historial.size());
    }

    public String reutilizarConocimiento(String tipoAtaque) {
        if (tipoAtaque.contains("INTRUSIÓN") || tipoAtaque.contains("BLOQUEO")) {
            conocimientoPrevio = "Estrategia recomendada: BLOQUEO_IPS (éxito histórico: 95%)";
        } else if (tipoAtaque.contains("TRÁFICO")) {
            conocimientoPrevio = "Estrategia recomendada: RESTRICCION_ACCESO (éxito histórico: 80%)";
        } else {
            conocimientoPrevio = "Estrategia recomendada: MONITOREO_REFORZADO (sin precedentes)";
        }
        System.out.println("[PERSISTENCIA] Conocimiento previo: " + conocimientoPrevio);
        return this.conocimientoPrevio;
    }

    public double getRecompensaAcumulada() { return recompensaAcumulada; }
}