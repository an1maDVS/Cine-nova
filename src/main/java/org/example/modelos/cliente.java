package org.example.modelos;

public class cliente {
    private String nombre;
    private Integer documento;
    private String correo;
    private Integer edad;
    private String direccion;
    private Integer telefono;
    private String metodoPago;
    private String historialCompras;

    public cliente() {
    }

    public cliente(String nombre, Integer documento, String correo, Integer edad, String direccion, Integer telefono, String nequi, String metodoPago) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.edad = edad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.metodoPago = metodoPago;
        this.historialCompras = historialCompras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getDocumento() {
        return documento;
    }

    public void setDocumento(Integer documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getHistorialCompras() {
        return historialCompras;
    }

    public void setHistorialCompras(String historialCompras) {
        this.historialCompras = historialCompras;
    }

    @Override
    public String toString() {
        return "cliente{" +
                "nombre='" + nombre + '\'' +
                ", documento=" + documento +
                ", correo='" + correo + '\'' +
                ", edad=" + edad +
                ", direccion='" + direccion + '\'' +
                ", telefono=" + telefono +
                ", metodoPago='" + metodoPago + '\'' +
                ", historialCompras='" + historialCompras + '\'' +
                '}';
    }
}
