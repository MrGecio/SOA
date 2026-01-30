package edu.itq.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TableGeneratorTest {

	//Sirve para hacer distitas pruebas en codigo agrantiza que no importa quien le mueva se mantiene el codigo 
	@Test
	void GenerarTablaTest() {
		TableGenerator tableGenerator = new TableGenerator();
		String[] tabla = tableGenerator.generarTabla(7);
		String expectedResult = "2 x 7 =14";
		//assertEquals(expectedResult,tabla[1]);
		//assertEquals("2 x 7 = 49" , tabla[6]);
	}

	
	void GenerarTablasTest() {
		TableGenerator tableGenerator = new TableGenerator();
		String[][] tablas = tableGenerator.generarTablas(4,5,9);
		String expectedResult = "7 x 4 =28";
		String expectedResult2 = "2 x 9 =18";
		assertEquals(expectedResult,tablas[0][6]);
		assertEquals(expectedResult2 , tablas[2][1]);
	}
	
}

//Para probarlo le damos a run uwu
//Es mejor practica hacer pruebas unitarias 
//Ya que podemos hacer prubas del resultado que queremos sin andar imprimiendo en consola 

