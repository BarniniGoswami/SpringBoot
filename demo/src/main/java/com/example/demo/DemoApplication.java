package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		// Spring calls this by default on initiation
		// @SpringBootApplication contains @ComponentScan
		// This automatically scans through the pkg and sub-pkg
		// And creates internal image in the form of beans
		// On discovering @RestController it detects @GetMapping
		// And creates a routing table
		
		// mvn spring-boot:run
		// DemoApplication.main()
		// SpringApplication.run()
		// Component Scan        
		// Find HelloController        
		// Create Bean        
		// Find @GetMapping("/hello")        
		// Register URL Mapping        
		// Start Tomcat        
		// Browser GET /hello        
		// DispatcherServlet        
		// Lookup Mapping        
		// HelloController.hello()        
		// Return String        
		// HTTP Response
	}

}
