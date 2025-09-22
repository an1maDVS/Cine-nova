package org.example.modelos;

public class sala {
    private Integer numero;
    private Integer capacidad;
    private String tipo;
    private String empleado;
    private String sonido;
    private String pantalla;
    private String cine;
    private String aire;

    public sala() {
    }

    public sala(Integer numero, Integer capacidad, String tipo, String empleado, String sonido, String pantalla, String cine, String aire) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.empleado = empleado;
        this.sonido = sonido;
        this.pantalla = pantalla;
        this.cine = cine;
        this.aire = aire;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEmpleado() {
        return empleado;
    }

    public void setEmpleado(String empleado) {
        this.empleado = empleado;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public String getPantalla() {
        return pantalla;
    }

    public void setPantalla(String pantalla) {
        this.pantalla = pantalla;
    }

    public String getCine() {
        return cine;
    }

    public void setCine(String cine) {
        this.cine = cine;
    }

    public String getAire() {
        return aire;
    }

    public void setAire(String aire) {
        this.aire = aire;
    }

    @Override
    public String toString() {
        return "sala{" +
                "numero=" + numero +
                ", capacidad=" + capacidad +
                ", tipo='" + tipo + '\'' +
                ", empleado='" + empleado + '\'' +
                ", sonido='" + sonido + '\'' +
                ", pantalla='" + pantalla + '\'' +
                ", cine='" + cine + '\'' +
                ", aire='" + aire + '\'' +
                '}';
    }
}
