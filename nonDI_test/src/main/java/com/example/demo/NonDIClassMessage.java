package com.example.demo;

public class NonDIClassMessage implements NonDIInterfaceMessage {
	public String getMessage() {
		return "DIを使わない";
	}
}
