package model;

public class Produto extends Item {
	private double frete;
	private double seguro;
	
	
	public Produto(double custo, double margemLucro, double frete, double seguro) {
		super(custo, margemLucro);
		this.frete = frete;
		this.seguro = seguro;
	}


	public double getFrete() {
		return frete;
	}


	public void setFrete(double frete) {
		this.frete = frete;
	}


	public double getSeguro() {
		return seguro;
	}


	public void setSeguro(double seguro) {
		this.seguro = seguro;
	}
	
	
	
}
