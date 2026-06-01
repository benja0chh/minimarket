import java.util.ArrayList;

public class compra {

    private String nombreCliente;
    private ArrayList<producto> productos;

    public String getNombreCliente() {
        return nombreCliente;

    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public ArrayList<producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<producto> producto) {
        this.productos = producto;
    }

    public compra(String nombreCliente) {

        this.nombreCliente = nombreCliente;
        this.productos = new ArrayList<>();
    }



    public void mostrarCompra() {
        System.out.println("Nombre Cliente:" + nombreCliente);
        for (int i = 0; i < productos.size(); i++) {
            productos.get(i).mostrarinfo();
        }
    }
    public void agregarproducto(producto p) {
        productos.add(p);
    }

    public double calculartotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total= total + productos.get(i).getPrecio();

        }
        return total;

    }
}
