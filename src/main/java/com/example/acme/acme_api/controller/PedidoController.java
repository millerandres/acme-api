package com.example.acme.acme_api.controller;
import com.example.acme.acme_api.model.request.PedidoRequest;
import com.example.acme.acme_api.model.response.PedidoResponse;
import com.example.acme.acme_api.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
@Tag(name = "Pedidos", description = "API para gestión de envíos de pedidos ACME")
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping("/enviar")
    @Operation(
            summary = "Enviar pedido al sistema de envíos",
            description = "Recibe un pedido en formato JSON, lo transforma a XML SOAP, " +
                    "lo envía al endpoint externo y retorna la respuesta transformada a JSON"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Pedido procesado exitosamente",
            content = @Content(schema = @Schema(implementation = PedidoResponse.class))
    )
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public Mono<ResponseEntity<PedidoResponse>> enviarPedido(
            @RequestBody @Schema(description = "Datos del pedido en formato JSON")
            PedidoRequest pedidoRequest) {

        return pedidoService.procesarPedido(pedidoRequest)
                .map(ResponseEntity::ok)
                .onErrorResume(error ->
                        Mono.just(ResponseEntity.internalServerError().build())
                );
    }

    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Verifica que el servicio esté operativo")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("ACME Supply API is running"));
    }
}
