package animalesbasicos;

public class Gato {
	
	public String nombre;
	private int peso;
	
	public Gato(String unNombre) {
		nombre = unNombre;
		peso = 4000;
	}
 
	public void comer(Gato unNombre, int comida) {
		unNombre.peso=unNombre.peso+comida;
		
		System.out.println( nombre +" come "+ comida +" gramos de comida "+","
				+ "" +" ahora " +nombre+ " pesa "+peso+" gramos");
		
		
	}
	
	  
}
