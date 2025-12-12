package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.NumberConvert;
import com.example.Operator;

@RestController
public class MathController{
	
	private Operator math = new Operator();
	
	@RequestMapping("/convert/currency")
	public Double converterMoeda(@RequestParam String from, @RequestParam String to, @RequestParam String amount) throws Exception{
		return math.converterMoeda(from,to,NumberConvert.convertToDouble(amount));
	}
	
	@RequestMapping("/convert/unit/temperature")
	public Double converterTemperatura(@RequestParam String from, @RequestParam String to, @RequestParam String value) throws Exception{
		return math.converterTemperatura(from,to,NumberConvert.convertToDouble(value));
	}
}