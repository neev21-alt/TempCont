package com.neev.TemperatureConverter;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins="*")
public class TemperatureConverterController{

	private final TemperatureConverterService service;
	
	public TemperatureConverterController(TemperatureConverterService service){
		this.service = service;
	}

	@GetMapping("/celtofah/{c}")
	public String cetToFah(@PathVariable double c){
		return service.celToFah(c);
	}

	@GetMapping("/fahtocel/{f}")
	public String fahToCel(@PathVariable double f){
		return service.fahToCel(f);
	}
}
