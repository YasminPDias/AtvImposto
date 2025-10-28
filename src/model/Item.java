package model;

public abstract class Item {
	
	private double custo;
	private double margemLucro;
	
	public Item(double custo, double margemLucro) {
		this.custo = custo;
		this.margemLucro = margemLucro;
	}

	public double getCusto() {
		return custo;
	}

	public void setCusto(double custo) {
		this.custo = custo;
	}

	public double getMargemLucro() {
		return margemLucro;
	}

	public void setMargemLucro(double margemLucro) {
		this.margemLucro = margemLucro;
	}
	
	
}
