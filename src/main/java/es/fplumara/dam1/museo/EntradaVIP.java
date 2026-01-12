package es.fplumara.dam1.museo;

import java.time.LocalDate;

public class EntradaVIP extends Entrada implements ConAccesoRapido, Descontable{

	public EntradaVIP(String id, double precioBase, LocalDate fecha) {
		super(id, precioBase, fecha);
		// TODO Auto-generated constructor stub
	}
	private String zonaVIP;
	
	private int nivelPrioridad;

	public String getZonaVIP() {
		return zonaVIP;
	}

	public void setZonaVIP(String zonaVIP) {
		this.zonaVIP = zonaVIP;
	}

	public int getNivelPrioridad() {
		return nivelPrioridad;
	}

	public void setNivelPrioridad(int nivelPrioridad) {
		this.nivelPrioridad = nivelPrioridad;
	}

	@Override
	public int prioridadAcceso() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double aplicarDescuento(double cantidad) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	double precioFinal() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	String descripcion() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
