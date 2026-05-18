/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciberseguridadproteccionciudadano;

import java.util.ArrayList;
import java.util.List;

public class CapaPercepcion {

    private String datosEntorno;
    private String estadoSeguridad;
    private List<String> sensoresSistema;
    private List<String> alertasDetectadas;

    public CapaPercepcion() {
        this.sensoresSistema = new ArrayList<>();
        this.alertasDetectadas = new ArrayList<>();
    }

    public String obtenerDatosEntorno() {
        this.datosEntorno = "Tráfico_Red: 95% | Dispositivos_Activos: 12 | Conexiones_Externas: 3";
        System.out.println("[PERCEPCIÓN] Datos del entorno obtenidos: " + datosEntorno);
        return this.datosEntorno;
    }

    public String analizarEstadoSeguridad() {
        if (datosEntorno != null && datosEntorno.contains("Conexiones_Externas")) {
            this.estadoSeguridad = "ALERTA";
        } else {
            this.estadoSeguridad = "NORMAL";
        }
        System.out.println("[PERCEPCIÓN] Estado de seguridad: " + estadoSeguridad);
        return this.estadoSeguridad;
    }

    public List<String> recopilarSensores() {
        sensoresSistema.add("Sensor_Firewall: ACTIVO");
        sensoresSistema.add("Sensor_Antivirus: ACTIVO");
        sensoresSistema.add("Sensor_IPS: MONITOREANDO");
        System.out.println("[PERCEPCIÓN] Sensores recopilados: " + sensoresSistema);
        return this.sensoresSistema;
    }

    public List<String> detectarAlertas() {
        if ("ALERTA".equals(this.estadoSeguridad)) {
            alertasDetectadas.add("ALERTA_001: Conexión externa sospechosa detectada");
            alertasDetectadas.add("ALERTA_002: Patrón de tráfico inusual en puerto 8080");
        }
        System.out.println("[PERCEPCIÓN] Alertas detectadas: " + alertasDetectadas);
        return this.alertasDetectadas;
    }

    public String getEstadoSeguridad() { return estadoSeguridad; }
    public List<String> getAlertasDetectadas() { return alertasDetectadas; }
}