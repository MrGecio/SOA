/**
 * 
 */
package edu.itq;
import edu.itq.math.TableGenerator;

/**
 * 
 */
public class Principal {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
        TableGenerator generator = new TableGenerator();
        
        int numero = 7;
        String[] miTabla = generator.generarTabla(numero);
        
        System.out.println("Tabla del " + numero + ":");
        for (String linea : miTabla) {
            System.out.println(linea);
        }
    }
}

