import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Se encarga de guardar y consultar los tickets finalizados.
 *
 * Los tickets se almacenan en un archivo de texto llamado "tickets.txt".
 * De esta forma el historial permanece disponible aunque cerremos el programa
 * y volvamos a ejecutarlo más tarde.
 */
public class GestorTickets {

    private static final String NOMBRE_ARCHIVO = "tickets.txt";

    /**
     * Guarda un ticket al final del archivo.
     *
     * FileWriter con el parámetro true trabaja en modo "añadir", por lo que
     * no borra los tickets guardados anteriormente.
     *
     * @return true si se ha guardado correctamente
     */
    public boolean guardarTicket(Ticket ticket) {
        if (ticket == null || ticket.getContadorProductos() == 0) {
            return false;
        }

        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(NOMBRE_ARCHIVO, true))) {

            escritor.write(ticket.generarTextoTicket());
            escritor.write("\n");
            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar el ticket: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lee el archivo línea a línea y muestra todos los tickets almacenados.
     */
    public void mostrarTicketsGuardados() {
        File archivo = new File(NOMBRE_ARCHIVO);

        if (!archivo.exists() || archivo.length() == 0) {
            System.out.println("Todavía no hay tickets guardados.");
            return;
        }

        System.out.println("\n========== HISTORIAL DE TICKETS ==========");

        try (BufferedReader lector = new BufferedReader(
                new FileReader(archivo))) {

            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer los tickets: " + e.getMessage());
        }
    }

    // Clases internas para respetar las claves exactas del ejemplo JSON
    private static class ProductoJSON {
        String nombre;
        double precio;

        ProductoJSON(String nombre, double precio) {
            this.nombre = nombre;
            this.precio = precio;
        }
    }

    private static class TicketJSON {
        String cliente;
        String camarero;
        List<ProductoJSON> productos;
        double total;
    }

    public boolean exportarTicketJSON(Ticket ticket) {
        if (ticket == null) {
            return false;
        }

        TicketJSON dto = new TicketJSON();
        dto.cliente = (ticket.getCliente() != null) ? ticket.getCliente().getNombre() : "Sin cliente";
        dto.camarero = (ticket.getCamarero() != null) ? ticket.getCamarero().getNombre() : "Sin camarero";
        dto.productos = new ArrayList<>();

        for (Producto p : ticket.getProductos()) {
            dto.productos.add(new ProductoJSON(p.getNombre(), p.getPrecio()));
        }

        dto.total = Math.round(ticket.calcularTotal() * 100.0) / 100.0;

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter escritor = new FileWriter("ticket.json", StandardCharsets.UTF_8)) {
            gson.toJson(dto, escritor);
            System.out.println("Archivo ticket.json generado correctamente.");
            return true;
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo ticket.json: " + e.getMessage());
            return false;
        }
    }
}
