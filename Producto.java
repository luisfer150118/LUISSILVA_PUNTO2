public class Producto {
    private String Nom_producto;
    private int cantidad;
    public Producto(String nom_producto, int cantidad) {
        Nom_producto = nom_producto;
        this.cantidad = cantidad;
    }
    public Producto() {
    }
    public String getNom_producto() {
        return Nom_producto;
    }
    public void setNom_producto(String nom_producto) {
        Nom_producto = nom_producto;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
}
