package com.galindo.task1;

import com.galindo.task1.entities.Order;
import com.galindo.task1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Task1Application implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Task1Application.class, args);
	}


@Override
	public void run (String... args) throws Exception {
		Order order = new Order(1309,150.0,20.0);

		System.out.println("Pedido código "+ order.getCode());
		System.out.println("Valor total : R$ " + String.format("%.2f", orderService.total(order)));
	}

}
