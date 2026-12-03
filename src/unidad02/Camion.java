/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad02;

/**
 *
 * @author eliez
 */

import java.text.DecimalFormat;

public class Camion extends Vehiculo {

    private int toneladas;
    private int numEjes;
    private Conductor conductor;

    public Camion() {
        super();
        this.toneladas = 0;
        this.numEjes = 0;
        this.conductor = new Conductor();
    }

    public Camion(String serie, String marca, String modelo, int anio,
                  float precio, int toneladas, int numEjes,
                  Conductor conductor) {
        super(serie, marca, modelo, anio, precio);
        this.toneladas = toneladas;
        this.numEjes = numEjes;
        this.conductor = conductor;
    }

    public int getToneladas() {
        return toneladas;
    }

    public void setToneladas(int toneladas) {
        this.toneladas = toneladas;
    }

    public int getNumEjes() {
        return numEjes;
    }

    public void setNumEjes(int numEjes) {
        this.numEjes = numEjes;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    @Override
    public float calcularImpuesto(int anioActual) {
        int antiguedad = anioActual - anio;

        if (antiguedad <= 3) {
            return toneladas * 500.0f;
        }

        return precio * TASA_BASE;
    }

    public float sueldoConductor(int tipoConductor) {
        switch (tipoConductor) {
            case 1:
                return 15000.0f * 12;
            case 2:
                return 25000.0f * 12;
            case 3:
                return 32000.0f * 12;
            default:
                return 0.0f;
        }
    }

    public float calcularISR() {
        float sueldoAnual = sueldoConductor(conductor.getTipoConductor());
        return sueldoAnual * 0.16f;
    }

    @Override
    public void imprimir() {
        DecimalFormat formato = new DecimalFormat(FORMATO);

        System.out.println("Tipo: Camion");
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
        System.out.println("Precio: $" + formato.format(precio));
        System.out.println("Toneladas de carga: " + toneladas);
        System.out.println("Numero de ejes: " + numEjes);
    }
}