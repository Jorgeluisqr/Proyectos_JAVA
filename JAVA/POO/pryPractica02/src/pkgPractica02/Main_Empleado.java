
package pkgPractica02;

/**
 *
 * @author Jorge Luis Quispe Rojas
 */
public class Main_Empleado {

    public void listar(Empleado e){
        System.out.println("CODIGO     : " + e.getCodigo());
        System.out.println("NOMBRE     : " + e.getNombre());
        System.out.println("HORAS      : " + e.getHoras());
        System.out.println("TARIFA     : " + e.getTarifa());
        System.out.println("SUELDO NETO: " + e.get_SueldoNeto());
        System.out.println("==================================");
    }    
    
    public static void main(String[] args) {
        // TODO code application logic here
        int codigo = 1;
        double tarifa = 20.5;
        int horas =160;
        String nombre = "Jorge Quispe";
        
        Empleado empl = new Empleado(codigo, nombre, horas, tarifa);
        
        Main_Empleado e = new Main_Empleado();
        e.listar(empl);
        
        double nueva_Tarifa = tarifa + (tarifa * 0.10);
        empl.setTarifa(nueva_Tarifa);
        
        e.listar(empl);
    }
    
}
