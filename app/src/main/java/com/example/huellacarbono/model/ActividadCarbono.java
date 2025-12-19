package com.example.huellacarbono.model;

public class ActividadCarbono {
    private int id;
    private String tipoActividad;
    private double cantidad;
    private double emisionesCO2;
    private String fecha;


    public ActividadCarbono(String tipoActividad, double cantidad, String fecha) {
        this.tipoActividad = tipoActividad;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.emisionesCO2 = calcularEmisiones();
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTipoActividad() { return tipoActividad; }
    public void setTipoActividad(String tipoActividad) { this.tipoActividad = tipoActividad; }
    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }
    public double getEmisionesCO2() { return emisionesCO2; }
    public void setEmisionesCO2(double emisionesCO2) { this.emisionesCO2 = emisionesCO2; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public double calcularEmisiones() {
        if (tipoActividad.equals("transporte")) {
            return cantidad * 0.21;
        } else if (tipoActividad.equals("energía")) {
            return cantidad * 0.38;
        } else if (tipoActividad.equals("alimentación")) {
            return cantidad * 2.5;
        }
        return 0.0;
    }


    public String getResumen() {
        return "Tipo: " + tipoActividad + " | Cantidad: " + cantidad +
                " | Emisiones: " + String.format("%.2f", emisionesCO2) + " kg CO₂" +
                " | Fecha: " + fecha;
    }
}