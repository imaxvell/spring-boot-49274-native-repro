package com.example.repro49274;

import org.springframework.web.service.annotation.GetExchange;

public interface MyClient {

	@GetExchange("/")
	void hello();

}