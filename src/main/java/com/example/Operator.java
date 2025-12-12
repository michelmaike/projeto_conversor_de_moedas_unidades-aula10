package com.example;

import java.util.HashMap;
import java.util.Map;

import com.example.exception.UnsupportedMathOperationException;

public class Operator{
	
	private static final Map<String,Double> taxas = new HashMap<>();
	
	static{
		taxas.put("USD_BRL",5.60);
		taxas.put("USD_EUR",0.85);
		taxas.put("BRL_USD",0.2);
		taxas.put("BRL_EUR",0.17);
		taxas.put("EUR_USD",1.18);
		taxas.put("EUR_BRL",5.88);
	}
	
	public Double converterMoeda(String de,String para,Double valor){
		if(valor < 0){
			throw new UnsupportedMathOperationException("valores negativos não são permitidos");
		}
		
		if(de.equalsIgnoreCase(para)){
			return valor;
		}
		
		String chave = de.toUpperCase() +"_" +para.toUpperCase();
		Double taxa = taxas.get(chave);
		
		if(taxa == null){
			throw new UnsupportedMathOperationException("conversão não suportada: " + de + " para " + para);
		}
		
		return valor * taxa;
	}
	
	public Double converterTemperatura(String de,String para,Double valor){
		if(de.equalsIgnoreCase(para)){
			return valor;
		}
		
		if(de.equalsIgnoreCase("C") && para.equalsIgnoreCase("F")){
			return (valor * 9/5) + 32;
		}else if(de.equalsIgnoreCase("F") && para.equalsIgnoreCase("C")){
			return (valor - 32) * 5/9;
		}
		
		throw new UnsupportedMathOperationException("conversão não suportada: " + de + " para " + para);
	}
}