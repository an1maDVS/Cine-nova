package org.example;

import org.example.modelos.*;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE RESERVAS CINEMAS PROCINAL ===\n");

        System.out.println("--- CLIENTES ---");

        cliente cliente1 = new cliente();
        cliente1.setNombre("Ana María López");
        cliente1.setDocumento(12345678);
        cliente1.setCorreo("ana.lopez@gmail.com");
        cliente1.setEdad(28);
        cliente1.setDireccion("Calle 85 #12-34, Bogotá");
        cliente1.setTelefono(300123456);
        cliente1.setMetodoPago("Tarjeta de Crédito");
        cliente1.setHistorialCompras("Avengers (2023), Titanic (2022)");

        cliente cliente2 = new cliente("Byron",10887356,"baironlozano2022@gmail.com",20,"carrera 26H",310471700,"Nequi","tarjeta de credito");

        System.out.println("Cliente 1: " + cliente1);
        System.out.println("Cliente 2: " + cliente2);
        System.out.println();

        System.out.println("--- PELÍCULAS ---");

        peliculas pelicula1 = new peliculas();
        pelicula1.setTitulo("Prince of persia");
        pelicula1.setGenero("Ciencia Ficción/Aventura");
        pelicula1.setDuracion(192);
        pelicula1.setActor("Jake Gyllenhaal");
        pelicula1.setDirector("Mike Newell");
        pelicula1.setEntrada("VIP");
        pelicula1.setGuion("Boaz Yakin");
        pelicula1.setDescripcion("EPIC");

        peliculas pelicula2 = new peliculas("Pprince of persia", "accion", 116, "Jake Gyllenhaal", "Mike Newell", "VIP", "Jordan Mechner", "Encanto");

        System.out.println("Película 1: " + pelicula1);
        System.out.println("Película 2: " + pelicula2);
        System.out.println();

        System.out.println("--- SALAS ---");

        sala sala1 = new sala();
        sala1.setNumero(1);
        sala1.setCapacidad(150);
        sala1.setTipo("IMAX 3D");
        sala1.setEmpleado("punpun");
        sala1.setCine("central");
        sala1.setSonido("Dolby Atmos");
        sala1.setPantalla("realismo");
        sala1.setAire("muy frio");

        sala sala2 = new sala(2, 150, "accion", "Disponible", "100%", "4k", "Central", "muy frio/on");

        System.out.println("Sala 1: " + sala1);
        System.out.println("Sala 2: " + sala2);
        System.out.println();

        System.out.println("--- ASIENTOS ---");

        asiento asiento1 = new asiento();
        asiento1.setFila("A");
        asiento1.setNumero(10);
        asiento1.setEsVIP(true);
        asiento1.setUbicacion("Buenos aires");
        asiento1.setTipo("Reclinable Premium");
        asiento1.setEstado("Excelente");
        asiento1.setAccesibilidad("Acceso lateral amplio");
        asiento1.setOcupado(false);

        asiento asiento2 = new asiento("A", 6, true, "Buenos", "comedia", "Excelente", "lateral", false);

        System.out.println("Asiento 1: " + asiento1);
        System.out.println("Asiento 2: " + asiento2);
        System.out.println();

        System.out.println("--- RESERVAS ---");

        reserva reserva1 = new reserva();
        reserva1.setIdReserva(2006);
        reserva1.setCliente("Lil aiko");
        reserva1.setPelicula("Prince of persia");
        reserva1.setAsiento("A-3");
        reserva1.setFecha(LocalDate.of(2024, 3, 15));

        reserva reserva2 = new reserva(2006, "Carlos Rodríguez","Prince of persia","A-6",LocalDate.of(2025,9,4));

        System.out.println("Reserva 1: " + reserva1);
        System.out.println("Reserva 2: " + reserva2);
        System.out.println();
    }
}