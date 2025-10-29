package animalesbasicos;

public class Aplicacion {
	
	public Aplicacion() {
		
		Gato gatoUno= new Gato("Pepe");
		Gato gatoDos= new Gato("Hugo");
		
		
		gatoUno.comer(gatoUno, 100);
		gatoDos.comer(gatoDos, 700);
		
		Pajaro pajaroUno= new Pajaro("Pidgeot");
		Pajaro pajaroDos= new Pajaro("Articuno");
		
		pajaroUno.volar(pajaroUno, 6, 3);
		pajaroDos.volar(pajaroDos, 10, 2);
		
		
	}
	
	
	public static void main(String[] args) {
		Aplicacion aplicacion1 = new Aplicacion();
	

	}
 
	
}
