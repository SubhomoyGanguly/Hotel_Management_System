package com.hotel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
	
	@GetMapping("/stats")
	public void allDetails() {
		
	}
	
	@GetMapping("/recent-reservation")
	public void recentReservation() {
		
	}
	
}
