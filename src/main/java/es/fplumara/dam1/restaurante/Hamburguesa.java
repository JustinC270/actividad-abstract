package es.fplumara.dam1.restaurante;

public class Hamburguesa extends ProductoMenu implements Personalizable {
	public Hamburguesa(String id, String nombre, double precioBase, String tipoCarne) {
		
		super(id, nombre, precioBase);
		if(tipoCarne == null || tipoCarne.isBlank())
			throw new IllegalArgumentException("Tipo de carne no válida");
		this.tipoCarne = tipoCarne;
		// TODO Auto-generated constructor stub
	}

	private String tipoCarne;

	@Override
	double precioFinal() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	String ticketLine() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getTipoCarne() {
		return tipoCarne;
	}

	public void setTipoCarne(String tipoCarne) {
		this.tipoCarne = tipoCarne;
	}

	@Override
	public void anadirExtra(String nombre, double coste) {
		// TODO Auto-generated method stub
		
	}

}
	