import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventarioServicio {

    private List<Producto> productos;
    private List<Lote> lotes;

    // Constructor
    public InventarioServicio() {
        productos = new ArrayList<>();
        lotes = new ArrayList<>();
    }

    // Registrar producto
    public void registrarProducto(Producto producto) {
        productos.add(producto);
    }

    // Registrar lote
    public void registrarLote(Producto producto, Lote lote) {
        producto.agregarLote(lote);
        lotes.add(lote);
    }

    // Buscar producto por ID
    public Producto buscarProducto(String idProducto) {
        for (Producto p : productos) {
            if (p.getIdProducto().equals(idProducto)) {
                return p;
            }
        }
        return null;
    }

    // Eliminar producto
    public void eliminarProducto(String idProducto) {
        productos.removeIf(p -> p.getIdProducto().equals(idProducto));
    }

    // Procesar salida (PEPS)
    public void procesarSalida(String idProducto, int cantidad) {

        Producto producto = buscarProducto(idProducto);

        if (producto == null) {
            System.out.println("Producto no encontrado");
            return;
        }

        // Ordenar lotes por fecha de caducidad (PEPS)
        producto.getLotes().sort(
                Comparator.comparing(Lote::getFechaCaducidad)
        );

        int restante = cantidad;

        for (Lote lote : producto.getLotes()) {

            if (restante <= 0) break;

            int stock = lote.getCantidadStock();

            if (stock >= restante) {
                lote.setCantidadStock(stock - restante);
                restante = 0;
            } else {
                restante -= stock;
                lote.setCantidadStock(0);
            }
        }

        if (restante > 0) {
            System.out.println("Stock insuficiente");
        }
    }

    // Procesar entrada
    public void aplicarPEPS(Producto producto, int cantidad) {
        // Nota: PEPS aplica sobre salida, así que esto sería opcional
        System.out.println("Entrada registrada: " + cantidad);
    }

    // Mostrar inventario completo
    public String mostrarInventario() {

        StringBuilder sb = new StringBuilder();

        for (Producto p : productos) {
            sb.append(p.mostrarInfo()).append("\n");

            for (Lote l : p.getLotes()) {
                sb.append("  Lote: ").append(l.getIdLote())
                        .append(" | Stock: ").append(l.getCantidadStock())
                        .append(" | Estado: ").append(l.getEstadoLote())
                        .append("\n");
            }
        }

        return sb.toString();
    }
}