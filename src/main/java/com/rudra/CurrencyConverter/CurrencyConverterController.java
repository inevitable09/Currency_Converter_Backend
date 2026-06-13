package com.rudra.CurrencyConverter;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;

import tools.jackson.databind.node.ObjectNode;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@CrossOrigin(origins="*")
public class CurrencyConverterController {

	@Autowired
	CurrencyConverterService service;

	@PostMapping("/convert")
	public ObjectNode convert(@RequestBody ObjectNode input) {
		return service.convert(input);
	}
}
