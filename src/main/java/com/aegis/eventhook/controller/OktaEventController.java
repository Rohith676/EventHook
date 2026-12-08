package com.aegis.eventhook.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/okta/events")
public class OktaEventController {
	
	@GetMapping
	public Map<String, String> verifyEndpoint(@RequestHeader ("x-okta-verification-challenge") String verification){
		System.out.println("------------Okta Verification----------------");
		System.out.println("Verification token: " + verification);
		System.out.println("=========================================================");
		
		return Map.of("verification", verification);
	}
	
	@PostMapping
	public ResponseEntity<String> receiveEvent(@RequestBody String payload){
	    System.out.println("========== OKTA EVENT RECEIVED ==========");
	    System.out.println(payload);
	    System.out.println("==========================================");

	    return ResponseEntity.ok("Event received successfully");
	}

}
