package com.example.demo;

public class NonDIClassScreen {
	private NonDIInterfaceMessage NonDIinterfaceMessage;
	
	// コンストラクタ
	public NonDIClassScreen() {
		this.NonDIinterfaceMessage = new NonDIClassMessage();
	}
	
	// 表示処理
	public void screen() {
		String msg = NonDIinterfaceMessage.getMessage();
		System.out.println(msg);
	}
}
