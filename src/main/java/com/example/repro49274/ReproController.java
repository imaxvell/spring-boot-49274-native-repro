package com.example.repro49274;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReproController {

	private final MyClient myClient;

	public ReproController(MyClient myClient) {
		this.myClient = myClient;
	}

	@GetMapping("/hello")
	public void hello() {
		myClient.hello();
	}

}
