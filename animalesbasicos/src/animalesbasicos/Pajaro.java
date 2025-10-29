package animalesbasicos;

public class Pajaro {
	
	public String nombre;
	private String especie;
	
	
	public Pajaro(String unNombre) {
		
		nombre = unNombre;
		especie = "gorrión";
		
			
	}
	
	public void volar(Pajaro unNombre, int numerokm, int velocidad) {
		System.out.println( nombre +" es un "+ especie+ " , vuela "+ numerokm+"km"+
				" a una velocidad de "+ velocidad+" km/h ");
		
	}

}
