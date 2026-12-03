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

public class Automovil extends Vehiculo {

    private int numPuertas;
    private String combustible;

    public Automovil() {
        super();
        this.numPuertas = 0;
        this.combustible = "";
    }

    public Automovil(String serie, String marca, String modelo,
                     int anio, float precio, int numPuertas,
                     String combustible) {
        super(serie, marca, modelo, anio, precio);
        this.numPuertas = numPuertas;
        this.combustible = combustible;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    @Override
    public float calcularImpuesto(int anioActual) {
        int antiguedad = anioActual - anio;
        float pagoBase = precio * TASA_BASE;

        if (antiguedad < 3) {
            return pagoBase * 0.10f;
        }

        return pagoBase * 0.02f;
    }

    @Override
    public void imprimir() {
        DecimalFormat formato = new DecimalFormat(FORMATO);

        System.out.println("Tipo: Automovil");
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
        System.out.println("Precio: $" + formato.format(precio));
        System.out.println("Numero de puertas: " + numPuertas);
        System.out.println("Combustible: " + combustible);
    }
}