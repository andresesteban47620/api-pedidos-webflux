package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PedidoService {

    // Pedidos almacenados en memoria
    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Carlos", 150.00, "APROBADO"),
            new Pedido(2L, "Ana", 80.00, "PENDIENTE"),
            new Pedido(3L, "Luis", 100.00, "APROBADO"),
            new Pedido(4L, "Carlos", 250.00, "APROBADO"),
            new Pedido(5L, "Ana", 120.00, "APROBADO"),
            new Pedido(6L, "Maria", 90.00, "APROBADO"),
            new Pedido(7L, "Pedro", 200.00, "PENDIENTE")
    );

    // Interfaces funcionales y expresiones lambda
    private final Predicate<Pedido> aprobado =
            p -> "APROBADO".equals(p.getEstado())
                    && p.getTotal() >= 100;

    private final Function<Pedido, String> nombreCliente =
            p -> p.getCliente().toUpperCase(Locale.ROOT);

    private final Consumer<Pedido> resumen =
            p -> System.out.println(
                    "Pedido: " + p.getId()
                            + " Cliente: " + p.getCliente()
                            + " Total: $" + p.getTotal()
            );

    private final Supplier<String> mensaje =
            () -> "Sistema de pedidos activo";

    // Procesamiento mediante Streams API
    public List<String> obtenerClientesAprobados() {
        return pedidos.stream()
                .filter(aprobado)
                .map(nombreCliente)
                .distinct()
                .sorted()
                .toList();
    }

    public void mostrarResumen() {
        System.out.println(mensaje.get());
        pedidos.forEach(resumen);
        System.out.println(obtenerClientesAprobados());
    }

    // Programación reactiva con Flux
    public Flux<Pedido> obtenerTodos() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> obtenerAprobados() {
        return obtenerTodos()
                .filter(aprobado);
    }

    // Programación reactiva con Mono
    public Mono<Pedido> buscarPorId(Long id) {
        return obtenerTodos()
                .filter(p -> p.getId().equals(id))
                .next();
    }

    // Eventos reactivos SSE
    public Flux<Pedido> obtenerEventos() {
        return obtenerTodos()
                .delayElements(Duration.ofSeconds(1));
    }
}