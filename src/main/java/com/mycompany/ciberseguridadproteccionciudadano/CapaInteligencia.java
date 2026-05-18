/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciberseguridadproteccionciudadano;

import java.util.List;

public class CapaInteligencia {

    private String modeloIA;
    private String decisionIA;
    private int nivelRiesgo;
    private String estrategiaMitigacion;
    private String accionEjecutada;

    public CapaInteligencia() {
        this.modeloIA = "Modelo_RL_v1.0";
    }

    public String cargarModeloIA() {
        System.out.println("[INTELIGENCIA] Modelo IA cargado: " + modeloIA);
        return this.modeloIA;
    }

    public String generarDecisionIA(String estadoSeguridad, List<String> alertas) {
        if ("ALERTA".equals(estadoSeguridad) && !alertas.isEmpty()) {
            this.decisionIA = "BLOQUEO_AUTOMATICO";
        } else {
            this.decisionIA = "MONITOREO_CONTINUO";
        }
        System.out.println("[INTELIGENCIA] Decisión del Agente IA: " + decisionIA);
        return this.decisionIA;
    }

    public int calcularNivelRiesgo(List<String> alertas) {
        this.nivelRiesgo = alertas.size() * 3;
        if (nivelRiesgo > 7) {
            System.out.println("[INTELIGENCIA] Nivel de riesgo CRÍTICO: " + nivelRiesgo + "/10");
        } else {
            System.out.println("[INTELIGENCIA] Nivel de riesgo MODERADO: " + nivelRiesgo + "/10");
        }
        return this.nivelRiesgo;
    }

    public String seleccionarEstrategia(int nivelRiesgo) {
        if (nivelRiesgo > 7) {
            this.estrategiaMitigacion = "BLOQUEO_IPS + NOTIFICACION_EMERGENCIA";
        } else if (nivelRiesgo > 4) {
            this.estrategiaMitigacion = "RESTRICCION_ACCESO + ALERTA_USUARIO";
        } else {
            this.estrategiaMitigacion = "MONITOREO_REFORZADO";
        }
        System.out.println("[INTELIGENCIA] Estrategia seleccionada: " + estrategiaMitigacion);
        return this.estrategiaMitigacion;
    }

    public String ejecutarAccion(String estrategia) {
        this.accionEjecutada = "EJECUTANDO: " + estrategia;
        System.out.println("[INTELIGENCIA] " + accionEjecutada);
        return this.accionEjecutada;
    }

    public String getDecisionIA() { return decisionIA; }
    public int getNivelRiesgo() { return nivelRiesgo; }
    public String getAccionEjecutada() { return accionEjecutada; }
}
