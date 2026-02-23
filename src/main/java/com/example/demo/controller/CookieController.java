package com.example.demo.controller;

import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;


@RestController
public class CookieController {
	
	@GetMapping("/requestCookie")
	public String setCookie(HttpServletResponse response) {
		
		Cookie cookie = new Cookie("username", "Aditya");
		
		cookie.setPath("/"); // available for the entire website
		cookie.setMaxAge(60); // maximum age of cookie is 60seconds
		response.addCookie(cookie); // sends cookie to the browser
		
		return "Cookie is created"; // add the cookie in the response and send to the client
	}
	
	
	@GetMapping("/getCookie")
	public String getCookie(@CookieValue(value = "username", defaultValue = "No cookie found") String username) {
		return "Cookie value is: " + username;
	}
}
