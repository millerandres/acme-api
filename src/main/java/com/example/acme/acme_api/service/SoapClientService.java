package com.example.acme.acme_api.service;
import com.example.acme.acme_api.model.response.PedidoResponse;
import com.example.acme.acme_api.transformer.XmlToJsonTransformer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class SoapClientService {

    private final WebClient webClient;
    private final XmlToJsonTransformer xmlToJsonTransformer;

    public Mono<PedidoResponse> sendSoapRequest(String xmlRequest) {
        log.info("Enviando request SOAP al endpoint externo");

        return webClient.post()
                .uri("/v3/19217075-6d4e-4818-98bc-416d1feb7b84")
                .header("Content-Type", "application/xml")
                .header("Accept", "application/xml")
                .bodyValue(xmlRequest)
                .retrieve()
                .bodyToMono(String.class)
                .map(xmlToJsonTransformer::transform)
                .doOnSuccess(response ->
                        log.info("Respuesta recibida: codigoEnvio={}", response.getCodigoEnvio())
                )
                .doOnError(error ->
                        log.error("Error llamando al endpoint SOAP: {}", error.getMessage())
                );
    }
}