/**
 * 
 */
package edu.itq.math;

/**
 * 
 */
public class TableGenerator {

	/**
	 * @param args
	 * Genera la tabla de multiplicaion de un numero dado 
	 * @param numero Numero de la tabla de multiplicaion
	 * @return Estructura de la multiplicacion
	 * 
	 * ejm 
	 * 
	 * numro = 6
	 * 
	 * return 
	 * 
	 * "6x1=6"
	 * "6x2=12"
	 * "6x3=18"
	 * ...
	 * 
	 */

		// TODO Auto-generated method stub
		public String[] generarTabla(int numero){
			String[] generarTabla = new String[10];
			//Se instancia el tipo de dato e instacioamos 10 operaciones
			for(int i =1 ; i<=10 ; i++) {
				
				generarTabla[i-1]= i + "X" + numero + " = " + (i*numero);
				
			}
			return generarTabla;
			
		}

	


///public String[] generarTabla(int ... numero
//Hay que hacerlo con n numeros y n tablas osease si te doy 6 7 8 1 4 me das esas tablas la del 6 7 8 1 4 
//Se usa un madre que se llama variant o algo asi 


		public String[][] generarTablas(int... numeros) {			
			String[][] tablas = new String[numeros.length][10];				
			int index = 0;
			for (int numero: numeros) {
				
				
				String[]tabla = generarTabla(numero);
				tablas[index++] = tabla;
				
			}
			
					return tablas;
		}






}