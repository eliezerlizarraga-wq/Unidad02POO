/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad02;

/**
 *
 * @author eliez
 */
public class Conductor {

    private String numLicencias;
    private String nombre;
    private String domicilio;
    private String telefono;
    private int tipoConductor;

    public Conductor() {
        this("", "", "", "", 0);
    }

    public Conductor(String numLicencias, String nombre, String domicilio,
                     String telefono, int tipoConductor) {
        this.numLicencias = numLicencias;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.tipoConductor = tipoConductor;
    }

    public String getNumLicencias() {
        return numLicencias;
    }

    public void setNumLicencias(String numLicencias) {
        this.numLicencias = numLicencias;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getTipoConductor() {
        return tipoConductor;
    }

    public void setTipoConductor(int tipoConductor) {
        this.tipoConductor = tipoConductor;
    }
}