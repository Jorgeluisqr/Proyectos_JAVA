
package pkgPractica02;

import java.util.Scanner;

/**
 *
 * @author Jorge Luis Quispe Rojas
 */
public class Main_Producto {

    public void listar(Producto p){
        
        System.out.println("CODIGO            : " + p.getCodigo());
        System.out.println("DESCRIPCION       : " + p.getDescripcion());
        System.out.println("CANTIDAD          : " + p.getCantidad());
        System.out.println("PRECIO UNITARIO   : " + p.getPrecio_unitario());
        System.out.println("IMPORTE EN SOLES  : " + String.format("%.2f", p.get_Importe_Soles()));
        System.out.println("IMPORTE EN DOLARES: " + String.format("%.2f", p.get_Importe_Dolares(3.5)));
        System.out.println("==================================");
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scr = new Scanner(System.in);
        System.out.print("Ingrese código del Producto: ");
        int codigo = scr.nextInt();
        System.out.print("Ingrese descripción del Producto: ");
        String descripcion = scr.next();
        System.out.print("Ingrese cantidad del Producto: ");
        int cantidad = scr.nextInt();
        System.out.print("Ingrese precio del Producto: ");
        double precio_unitario = scr.nextDouble();       
        
        System.out.println("==================================");    
        
        Producto producto = new Producto(codigo, descripcion, cantidad, precio_unitario);
        
        Main_Producto p = new Main_Producto();
        p.listar(producto);
        
        double nuevo_precio = precio_unitario - (precio_unitario * 0.07);
        producto.setPrecio_unitario(nuevo_precio);
        p.listar(producto);        
        
    }
    
}
