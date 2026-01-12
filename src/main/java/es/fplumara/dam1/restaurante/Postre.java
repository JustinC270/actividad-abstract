package es.fplumara.dam1.restaurante;

public class Postre extends ProductoMenu {
	public Postre(String id, String nombre, double precioBase, boolean esCasero) {
		super(id, nombre, precioBase);
		// TODO Auto-generated constructor stub
	}

	private boolean esCasero;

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

	public boolean isEsCasero() {
		return esCasero;
	}

	public void setEsCasero(boolean esCasero) {
		this.esCasero = esCasero;
	}
	
	
}
