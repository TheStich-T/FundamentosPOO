
package org.antonyperez.system;
import org.antonyperez.model.Perro;
     
/**
 *
 * @author Antoy Perez
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo estoy en kinal");
        Perro perro1 = new Perro();
        
        perro1.setNombre("Chuleta");
        System.out.println("El nombre del perro: " + perro1.getNombre());
        
        perro1.traerPelota();
    }
    
    
    
}
