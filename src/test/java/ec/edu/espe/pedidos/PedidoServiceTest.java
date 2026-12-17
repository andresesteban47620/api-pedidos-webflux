package ec.edu.espe.pedidos;

import ec.edu.espe.pedidos.model.Pedido;
import ec.edu.espe.pedidos.service.PedidoService;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoServiceTest {
    @Test
    void ordenaClientesEnMayusculasSinDuplicados() {
        // Arrange: preparar el servicio y los nombres esperados
        PedidoService servicio = new PedidoService();
        List<String> esperados = List.of("ANA", "CARLOS", "LUIS");

        // Act: procesar los pedidos con Streams
        List<String> resultado = servicio.obtenerClientesAprobados();

        // Assert: comprobar contenido, orden y ausencia de duplicados
        assertEquals(esperados, resultado);
    }

    @Test
    void filtraAprobadosIncluyendoElLimiteDeCien() {
        // Arrange
        PedidoService servicio = new PedidoService();
        // Act
        var ids = servicio.obtenerAprobados().map(Pedido::getId);
        // Assert
        StepVerifier.create(ids)
                .expectNext(1L, 3L, 4L, 5L)
                .verifyComplete();
    }

    @Test
    void encuentraPedidoExistente() {
        // Arrange
        PedidoService servicio = new PedidoService();
        // Act
        var resultado = servicio.buscarPorId(1L);
        // Assert
        StepVerifier.create(resultado)
                .assertNext(p -> {
                    assertEquals(Long.valueOf(1), p.getId());
                    assertEquals("Carlos", p.getCliente());
                    assertEquals(150.0, p.getTotal());
                    assertEquals("APROBADO", p.getEstado());
                })
                .verifyComplete();
    }

    @Test
    void completaSinEmitirParaIdInexistente() {
        // Arrange
        PedidoService servicio = new PedidoService();
        // Act
        var resultado = servicio.buscarPorId(999L);
        // Assert
        StepVerifier.create(resultado).verifyComplete();
    }
}
