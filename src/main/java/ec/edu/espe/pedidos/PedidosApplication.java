package ec.edu.espe.pedidos;

import ec.edu.espe.pedidos.service.PedidoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PedidosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PedidosApplication.class, args);
	}

	@Bean
	public CommandLineRunner ejecutarResumen(
			PedidoService pedidoService) {

		return args -> {
			System.out.println("===== RESUMEN DE PEDIDOS =====");
			pedidoService.mostrarResumen();
			System.out.println("==============================");
		};
	}
}