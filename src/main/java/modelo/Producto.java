
package modelo;


public class Producto {
    private String codigo;
    private String nombre;
    private Categoria categoria; // Asociación
     private String descripcion;

    public Producto(String codigo, String nombre, Categoria categoria, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + categoria.getNombre()+ " - " + descripcion;
    } 
}
