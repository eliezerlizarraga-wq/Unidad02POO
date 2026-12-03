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

public class TestVehiculo {

    public static void main(String[] args) {
        int anioActual = 2025;
        DecimalFormat formato = new DecimalFormat(Imprimible.FORMATO);

        Automovil automovil = new Automovil(
                "AUTO123", "Toyota", "Corolla", 2024, 350000.0f,
                4, "Gasolina"
        );

        Conductor conductor = new Conductor(
                "LIC789", "Juan Perez", "Calle Ficticia 123, CDMX",
                "55-1234-5678", 2
        );

        Camion camion = new Camion(
                "CAM456", "Volvo", "FH16", 2022, 950000.0f,
                12, 2, conductor
        );

        System.out.println("Anio para el calculo: " + anioActual);
        System.out.println();

        automovil.imprimir();
        float pagoBase = automovil.getPrecio() * Impuesto.TASA_BASE;
        System.out.println("Pago base: $" + formato.format(pagoBase));
        System.out.println("Impuesto anual: $"
                + formato.format(automovil.calcularImpuesto(anioActual)));

        System.out.println();
        camion.imprimir();
        System.out.println("Impuesto anual: $"
                + formato.format(camion.calcularImpuesto(anioActual)));

        System.out.println();
        Conductor asignado = camion.getConductor();
        System.out.println("Conductor asignado");
        System.out.println("Licencia: " + asignado.getNumLicencias());
        System.out.println("Nombre: " + asignado.getNombre());
        System.out.println("Domicilio: " + asignado.getDomicilio());
        System.out.println("Telefono: " + asignado.getTelefono());
        System.out.println("Tipo: " + asignado.getTipoConductor());

        float sueldoAnual = camion.sueldoConductor(asignado.getTipoConductor());
        System.out.println("Sueldo mensual: $" + formato.format(sueldoAnual / 12));
        System.out.println("Sueldo anual: $" + formato.format(sueldoAnual));
        System.out.println("ISR anual: $" + formato.format(camion.calcularISR()));
    }
}