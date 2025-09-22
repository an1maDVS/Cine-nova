package org.example.modelos;

public class asiento {
    public String fila;
    public Integer numero;
    public Boolean esVIP;
    public String ubicacion;
    public String tipo;
    public String estado;
    public String accesibilidad;
    public Boolean ocupado;

    public asiento() {
    }

    public asiento(String fila, Integer numero, Boolean esVIP, String ubicacion, String tipo, String estado, String accesibilidad, Boolean ocupado) {
        this.fila = fila;
        this.numero = numero;
        this.esVIP = esVIP;
        this.ubicacion = ubicacion;
        this.tipo = tipo;
        this.estado = estado;
        this.accesibilidad = accesibilidad;
        this.ocupado = ocupado;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Boolean getEsVIP() {
        return esVIP;
    }

    public void setEsVIP(Boolean esVIP) {
        this.esVIP = esVIP;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAccesibilidad() {
        return accesibilidad;
    }

    public void setAccesibilidad(String accesibilidad) {
        this.accesibilidad = accesibilidad;
    }

    public Boolean getOcupado() {
        return ocupado;
    }

    public void setOcupado(Boolean ocupado) {
        this.ocupado = ocupado;
    }

    @Override
    public String toString() {
        return "asiento{" +
                "fila='" + fila + '\'' +
                ", numero=" + numero +
                ", esVIP=" + esVIP +
                ", ubicacion='" + ubicacion + '\'' +
                ", tipo='" + tipo + '\'' +
                ", estado='" + estado + '\'' +
                ", accesibilidad='" + accesibilidad + '\'' +
                ", ocupado=" + ocupado +
                '}';
    }
}
