import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GestorCatalogo {
    private HashMap<String, ArrayList<Producto>> categorias;

    public GestorCatalogo() {
        this.categorias = new HashMap<>();
    }
    
    public void agregarProducto(Producto producto) {
        if (producto == null) return;

        String categ = producto.getCategoria();
        if (!categorias.containsKey(categ)) {
            categorias.put(categ, new ArrayList<>());
        }
        categorias.get(categ).add(producto);
    }

    public void mostrarCategoria(){
        System.out.println("\n=== CATÁLOGO POR CATEGORÍAS ===");
        for (Map.Entry<String, ArrayList<Producto>> entrada : categorias.entrySet()) {
            System.out.println("Categoría: " + entrada.getKey());
            for (Producto p : entrada.getValue()) {
                System.out.println("  - " + p.mostrarInformacion());
            }
        }
    }
}
