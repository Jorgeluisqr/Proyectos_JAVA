
package pkgPractica02;

/**
 *
 * @author Jorge Luis Quispe Rojas
 */
public class Producto {
    private int codigo;
    private String descripcion;
    private int cantidad;
    private double precio_unitario;

    public Producto(int codigo, String descripcion, int cantidad, double precio_unitario) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
    
    public double get_Importe_Soles(){
        return cantidad * precio_unitario;
    }
    
    public double get_Importe_Dolares(double tipo_cambio){
        if(tipo_cambio < 0){
            System.out.println("Tipo de cambio debe ser mayor a CERO.");
            tipo_cambio = 1;
        }        
        
        return get_Importe_Soles() / tipo_cambio;        
    }
    
}
