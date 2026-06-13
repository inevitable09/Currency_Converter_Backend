package com.rudra.CurrencyConverter;

import org.springframework.web.client.RestTemplate;

import org.springframework.beans.factory.annotation.Autowired;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.stereotype.Service;

@Service
public class CurrencyConverterService {

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	RestTemplate restTemplate;

	public ObjectNode convert(@RequestBody ObjectNode input) {

		try {
			// get data from FE
			double amount = input.get("amount").asDouble();
			String fromCurrency = input.get("fromCurrency").asText();
			String toCurrency = input.get("toCurrency").asText();

			// spring to API
			String url = "https://api.exchangerate-api.com/v4/latest/" + fromCurrency;
			String response = restTemplate.getForObject(url, String.class);
			JsonNode jsonData = objectMapper.readTree(response);

			//perform conversion
			double rate = jsonData.get("rates").get(toCurrency).asDouble();
			double ans = amount * rate;
			String ansStr = String.format("%.2f", ans);

			//spring send data to FE
			ObjectNode data = objectMapper.createObjectNode();
			data.put("status", "success");
			data.put("msg", ansStr);
			return data;
		} catch(Exception e) {
			ObjectNode err = objectMapper.createObjectNode();
			err.put("status", "failed");
			err.put("errmsg", e.getMessage());
			return err;
		}
	}
}
