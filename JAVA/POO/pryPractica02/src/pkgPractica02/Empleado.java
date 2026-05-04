
package pkgPractica02;

/**
 *
 * @author Jorge Luis Quispe Rojas
 */
public class Empleado {
    private int codigo;
    private String nombre;
    private int horas;
    private double tarifa;

    public Empleado(int codigo, String nombre, int horas, double tarifa) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.horas = horas;
        this.tarifa = tarifa;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHoras() {
        return horas;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }
    
    public double get_SueldoBruto(){
        return horas * tarifa;
    }
    
    public double get_Descuento(){
        return get_SueldoBruto()* 0.11;        
    }    
    
    public double get_SueldoNeto(){
        return get_SueldoBruto() - get_Descuento();        
    }     
}
