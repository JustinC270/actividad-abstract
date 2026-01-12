package es.fplumara.dam1.restaurante;

public class Ensalada extends ProductoMenu implements Personalizable, AptoPara {

	private String tamano; // Mediana o grande

	public Ensalada(String id, String nombre, double precioBase, String tamano) {
		super(id, nombre, precioBase);
		if (tamano == null || tamano.isBlank()) {
			throw new IllegalArgumentException("Debe ser mediana o grande");
		}
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean esApto(String apto) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void anadirExtra(String nombre, double coste) {
		// TODO Auto-generated method stub

	}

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

	public String getTamano() {
		return tamano;
	}

	public void setTamano(String tamano) {
		this.tamano = tamano;
	}

}
	