package com.nat.walnut;

import org.springframework.boot.SpringApplication;

public class TestWalnutApplication {

	public static void main(String[] args) {
		SpringApplication.from(WalnutApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
