package com.example.acme.acme_api.service;
import com.example.acme.acme_api.model.response.PedidoResponse;
import com.example.acme.acme_api.model.request.PedidoRequest;
import com.example.acme.acme_api.transformer.JsonToXmlTransformer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class PedidoService {

    private final JsonToXmlTransformer jsonToXmlTransformer;
    private final SoapClientService soapClientService;

    public Mono<PedidoResponse> procesarPedido(PedidoRequest pedidoRequest) {
        log.info("Procesando pedido: numPedido={}", pedidoRequest.getNumPedido());

        // Paso 1: Transformar JSON request a XML SOAP
        String xmlRequest = jsonToXmlTransformer.transform(pedidoRequest);
        log.debug("XML Request generado: {}", xmlRequest);

        // Paso 2: Enviar request SOAP y recibir respuesta
        return soapClientService.sendSoapRequest(xmlRequest);
    }
}