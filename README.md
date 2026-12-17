# API reactiva de pedidos

Taller individual 2.1 de Programación Avanzada, ESPE. El servicio consulta siete pedidos en memoria con Java 21, Spring Boot 3.5.16 y WebFlux. No requiere base de datos.

## Ejecución en Windows

Instala un JDK 21 y abre PowerShell en la carpeta que contiene pom.xml. La primera ejecución requiere acceso a Internet para descargar Maven y las dependencias.

```powershell
.\mvnw.cmd spring-boot:run
```

La consola muestra los siete pedidos y la lista de clientes filtrada y ordenada `[ANA, CARLOS, LUIS]`. Con la aplicación en ejecución, abre otra ventana de PowerShell.

```powershell
curl.exe -i http://localhost:8080/api/pedidos
curl.exe -i http://localhost:8080/api/pedidos/aprobados
curl.exe -i http://localhost:8080/api/pedidos/1
curl.exe -i http://localhost:8080/api/pedidos/999
curl.exe -N -i http://localhost:8080/api/pedidos/eventos
```

| Consulta | Resultado esperado |
|---|---|
| Todos | 200 y siete pedidos |
| Aprobados con total de al menos 100 | 200 y los pedidos 1, 3, 4 y 5 |
| ID 1 | 200 y el pedido de Carlos por 150 |
| ID 999 | 404 sin cuerpo |
| Eventos | 200 y siete eventos SSE, aproximadamente uno por segundo |

## Pruebas

Ejecuta las cuatro pruebas unitarias del servicio y las dos de integración HTTP desde la raíz del proyecto.

```powershell
.\mvnw.cmd "-Dtest=PedidoServiceTest,PedidoControllerTest" test
```

PedidoServiceTest usa JUnit 5 y StepVerifier. PedidoControllerTest usa WebTestClient con un servidor en un puerto aleatorio. Para ejecutar todas las pruebas del proyecto, incluida la de carga del contexto de Spring, usa `.\mvnw.cmd test`.
