package ec.edu.espe.pedidos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PedidoControllerTest {
    @Autowired
    private WebTestClient cliente;

    @Test
    void aprobadosDevuelve200YLosCuatroPedidosValidos() {
        cliente.get().uri("/api/pedidos/aprobados").exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBodyList(DatosPedido.class).hasSize(4)
                .value(pedidos -> {
                    assertEquals(List.of(1L, 3L, 4L, 5L),
                            pedidos.stream().map(DatosPedido::id).toList());
                    for (DatosPedido pedido : pedidos) {
                        assertEquals("APROBADO", pedido.estado());
                        assertTrue(pedido.total() >= 100);
                    }
                });
    }

    @Test
    void pedidoInexistenteDevuelve404SinCuerpo() {
        cliente.get().uri("/api/pedidos/999").exchange()
                .expectStatus().isNotFound()
                .expectBody().isEmpty();
    }

    record DatosPedido(Long id, String cliente, double total, String estado) {}
}
