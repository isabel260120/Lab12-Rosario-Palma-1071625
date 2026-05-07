public class Producto {
    private int key;
    private String nombre;
    private double precio;
    public Producto(int key, String nombre, double precio) {    //Constructor
        this.key = key;
        this.nombre = nombre;
        this.precio = precio;
    }
    public int getKey() {
        return key;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    @Override
    public String toString() {
        return "ID: " + key + ", Nombre producto: " + nombre + ", Precio: " + precio;
    }


}
