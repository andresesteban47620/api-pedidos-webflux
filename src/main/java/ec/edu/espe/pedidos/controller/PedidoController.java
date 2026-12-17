package ec.edu.espe.pedidos.controller;

import ec.edu.espe.pedidos.model.Pedido;
import ec.edu.espe.pedidos.service.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    // Inyección de dependencias por constructor
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Obtener todos los pedidos
    @GetMapping
    public Flux<Pedido> obtenerTodos() {
        return pedidoService.obtenerTodos();
    }

    // Obtener pedidos aprobados con total >= 100
    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return pedidoService.obtenerAprobados();
    }

    // Buscar pedido por identificador
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Pedido>> buscarPorId(
            @PathVariable("id") Long id) {

        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(
                        ResponseEntity.notFound().build()
                );
    }

    // Emisión de eventos SSE
    @GetMapping(value = "/eventos",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Pedido> obtenerEventos() {
        return pedidoService.obtenerEventos();
    }
}