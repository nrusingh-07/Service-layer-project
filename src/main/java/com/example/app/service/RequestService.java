package com.example.app.service;

import org.springframework.stereotype.Service;

@Service
public class RequestService {
public String generateMessage(int x) {
	return "HEllo userr" + x + "Welcome to kodnest";
}
}
