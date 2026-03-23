package com.example.acme.acme_api.transformer;

import com.example.acme.acme_api.model.response.PedidoResponse;
import com.example.acme.acme_api.model.response.SoapPedidoResponse;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class XmlToJsonTransformer {

    private final XmlMapper xmlMapper;

    public PedidoResponse transform(String xmlResponse) {
        try {
            // Extraer el cuerpo de la respuesta SOAP usando regex
            Pattern pattern = Pattern.compile(
                    "<EnvioPedidoResponse>.*?<Codigo>([^<]+)</Codigo>.*?<Mensaje>([^<]+)</Mensaje>.*?</EnvioPedidoResponse>",
                    Pattern.DOTALL
            );
            Matcher matcher = pattern.matcher(xmlResponse);

            if (matcher.find()) {
                String codigo = matcher.group(1);
                String mensaje = matcher.group(2);

                // Mapeo de campos XML → JSON según tabla de mapeo
                return PedidoResponse.builder()
                        .codigoEnvio(codigo)
                        .estado(mensaje)
                        .build();
            }

            // Fallback: intentar deserializar directamente
            SoapPedidoResponse soapResponse = xmlMapper.readValue(
                    extractBody(xmlResponse),
                    SoapPedidoResponse.class
            );

            return PedidoResponse.builder()
                    .codigoEnvio(soapResponse.getCodigo())
                    .estado(soapResponse.getMensaje())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error transformando XML a JSON", e);
        }
    }

    private String extractBody(String xml) {
        // Extrae el contenido entre <EnvioPedidoResponse> tags
        int start = xml.indexOf("<EnvioPedidoResponse>");
        int end = xml.indexOf("</EnvioPedidoResponse>") + 23;
        if (start != -1 && end != -1) {
            return xml.substring(start, end);
        }
        return xml;
    }
}