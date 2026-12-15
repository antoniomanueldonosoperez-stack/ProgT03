package tema03.hotel;

import java.time.LocalDate;

public class MainHotel {

    public static void main(String[] args) {

        
        try {
            Huesped huesped = new Huesped("CLI-01PT", "Ana García", "ana@correo.com", "gold");
            LocalDate fechaEntrada = LocalDate.now().plusDays(5);
            ReservaHotel reserva = new ReservaHotel("RES-2026", huesped, fechaEntrada, 3);

            System.out.println("=== Reserva válida ===");
            System.out.println("Localizador: " + reserva.getLocalizador());
            System.out.println("Huésped: " + reserva.getHuesped().getNombreCompleto());
            System.out.println("Fecha de entrada: " + reserva.getFechaEntrada());
            System.out.println("Fecha de salida: " + reserva.getFechaSalida());
            System.out.println("Importe total: " + reserva.calcularImporteTotal() + " €");
        } catch (IllegalArgumentException e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        
        System.out.println("\n=== Código de cliente inválido ===");
        try {
            Huesped huespedMalo = new Huesped("XXX-01ES", "Luis Pérez", "luis@correo.es", "estandar");
            System.out.println("Huésped creado: " + huespedMalo.getCodigoCliente());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        
        System.out.println("\n=== Localizador inválido ===");
        try {
            Huesped huesped = new Huesped("CLI-02ES", "Marta López", "marta@correo.com", "platinum");
            ReservaHotel reservaMala = new ReservaHotel("RES-ABCD", huesped, LocalDate.now().plusDays(2), 2);
            System.out.println("Reserva creada: " + reservaMala.getLocalizador());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        
        System.out.println("\n=== Fecha de entrada pasada ===");
        try {
            Huesped huesped = new Huesped("CLI-03PT", "Pedro Ruiz", "pedro@correo.es", "estandar");
            ReservaHotel reservaPasada = new ReservaHotel("RES-2026", huesped, LocalDate.now().minusDays(1), 4);
            System.out.println("Reserva creada: " + reservaPasada.getLocalizador());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
