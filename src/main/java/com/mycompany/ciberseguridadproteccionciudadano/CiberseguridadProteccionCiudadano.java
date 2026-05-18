/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ciberseguridadproteccionciudadano;

import java.util.List;

public class CiberseguridadProteccionCiudadano {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE CIBERSEGURIDAD - APRENDIZAJE POR REFUERZO ===\n");

        // CAPA 1: Percepción
        CapaPercepcion percepcion = new CapaPercepcion();
        percepcion.obtenerDatosEntorno();
        percepcion.analizarEstadoSeguridad();
        percepcion.recopilarSensores();
        percepcion.detectarAlertas();

        // CAPA 2: Inteligencia
        CapaInteligencia inteligencia = new CapaInteligencia();
        inteligencia.cargarModeloIA();
        inteligencia.generarDecisionIA(percepcion.getEstadoSeguridad(), percepcion.getAlertasDetectadas());
        inteligencia.calcularNivelRiesgo(percepcion.getAlertasDetectadas());
        inteligencia.seleccionarEstrategia(inteligencia.getNivelRiesgo());
        inteligencia.ejecutarAccion(inteligencia.getDecisionIA());

        // CAPA 3: Ejecución
        CapaEjecucion ejecucion = new CapaEjecucion();
        String resultado = ejecucion.verificarResultado(inteligencia.getAccionEjecutada());
        ejecucion.calcularRecompensa(resultado);
        ejecucion.registrarAccion(inteligencia.getAccionEjecutada(), resultado);
        ejecucion.guardarMemoria(inteligencia.getAccionEjecutada(), ejecucion.getRecompensaSistema());

        // CAPA 4: Persistencia
        CapaPersistencia persistencia = new CapaPersistencia();
        persistencia.actualizarAprendizaje(ejecucion.getMemoriaSistema(), ejecucion.getRecompensaSistema());
        List<String> historial = persistencia.cargarHistorialEventos();
        persistencia.mostrarHistorialEvento(historial);
        persistencia.reutilizarConocimiento("INTRUSIÓN");

        System.out.println("\n=== CICLO DE APRENDIZAJE COMPLETADO ===");
    }
}