package model;

public class Calculadora {
	
	public double calcular(Produto produto, double aliquotaICMS, double aliquotaIPI) {
		
		double baseCalculo = produto.getCusto()+ produto.getFrete()+ produto.getMargemLucro();
		
		double valorIPI = baseCalculo * aliquotaIPI;
		double valorICMS = baseCalculo * aliquotaICMS;
		
		double valorMargemLucro = produto.getCusto() * produto.getMargemLucro();
		
		double precoFinal = produto.getCusto() + valorIPI + valorICMS + valorMargemLucro;
		
		return precoFinal;
		
	}
	
	public double calcular(Servico servico, double aliquotaISS) {
		double valorISS = servico.getCusto() * aliquotaISS;
		double valorMargemLucro = servico.getCusto() * servico.getMargemLucro();
		double precoFinal = valorISS + valorMargemLucro;
		return precoFinal;
	}
}
