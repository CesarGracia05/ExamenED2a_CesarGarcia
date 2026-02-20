package examen;
/* @author CésarGarcía Nombre del autor
 * @version 1.2 Número de versión
 */
public class Fecha{ //clase
	public static boolean fechaValida = false; //atributo
	public static boolean validarFecha(int anio, int mes, int dia){ //metodo
		fechaValida = false;
		if ((dia>0)&&(mes>0)&&(anio>0)) {
			if ((mes <=12)&&(dia <=31)) {	
				if (mes ==2) {
					fechaValida = dia <=28;
				}else if (mes%2 == 0) {
					fechaValida = dia <=30;
				}else {
					fechaValida = dia <=31;
				}
			}
		}
		return fechaValida;	//@return El atributo que devuelve
	}
}