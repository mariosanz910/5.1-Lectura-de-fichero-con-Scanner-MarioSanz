public class Producto {
    private String categoria;
    private String nombre;
    public double precioproducto;
    public int stockproducto;

    public Producto(String categoria, String nombre, double precio, int stock) {
        this.categoria = categoria;
        this.nombre = nombre;
        this.precioproducto = precio;
        this.stockproducto = stock;
    }

    public void mostrar() {
        System.out.println(nombre + " (" + categoria + ") -- Precio: " + precioproducto + " €  -- Stock: " + stockproducto);
    }
}
