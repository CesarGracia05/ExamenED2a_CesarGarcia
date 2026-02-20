package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {

	@Test
	void CP1() {
		int dia = 0;
		int mes = 1;
		int anio = 1;
		boolean valorIntroducido;
		boolean valorEsperado = false; 
		assertEquals(valorEsperado, validarFecha(dia,mes,anio));
	}
	
	@Test
	void CP2() {
		int dia = 1;
		int mes = 0;
		int anio = 1;
		boolean valorIntroducido;
		boolean valorEsperado = false; 
		assertEquals(valorEsperado, validarFecha(dia,mes,anio));
	}
	
	@Test
	void CP3() {
		int dia = 1;
		int mes = 1;
		int anio = 0;
		boolean valorIntroducido;
		boolean valorEsperado = false; 
		assertEquals(valorEsperado, validarFecha(dia,mes,anio));
	}
	
	@Test
	void CP4() {
		int dia = 5;
		int mes = 2;
		int anio = 1;
		boolean valorIntroducido;
		boolean valorEsperado = false; 
		assertEquals(valorEsperado, validarFecha(dia,mes,anio));
	}
	
	@Test
	void CP5() {
		int dia = 2;
		int mes = 4;
		int anio = 1;
		boolean valorIntroducido;
		boolean valorEsperado = false; 
		assertEquals(valorEsperado, validarFecha(dia,mes,anio));
	}

}
