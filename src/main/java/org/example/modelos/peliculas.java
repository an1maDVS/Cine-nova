package org.example.modelos;

public class peliculas {
    public String titulo;
    public String genero;
    public Integer duracion;
    public String actor;
    public String director;
    public String entrada;
    public String guion;
    public String descripcion;

    public peliculas() {
    }

    public peliculas(String titulo, String genero, Integer duracion, String actor, String director, String entrada, String guion, String descripcion) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.actor = actor;
        this.director = director;
        this.entrada = entrada;
        this.guion = guion;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getEntrada() {
        return entrada;
    }

    public void setEntrada(String entrada) {
        this.entrada = entrada;
    }

    public String getGuion() {
        return guion;
    }

    public void setGuion(String guion) {
        this.guion = guion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "peliculas{" +
                "titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion +
                ", actor='" + actor + '\'' +
                ", director='" + director + '\'' +
                ", entrada='" + entrada + '\'' +
                ", guion='" + guion + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
