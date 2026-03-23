package com.example.acme.acme_api.transformer;
import com.example.acme.acme_api.model.request.PedidoRequest;
import com.example.acme.acme_api.model.request.SoapPedidoRequest;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JsonToXmlTransformer {

    private final XmlMapper xmlMapper;

    public String transform(PedidoRequest pedidoRequest) {
        // Mapeo de campos JSON → XML según tabla de mapeo
        SoapPedidoRequest soapRequest = SoapPedidoRequest.builder()
                .pedido(pedidoRequest.getNumPedido())
                .cantidad(pedidoRequest.getCantidadPedido())
                .ean(pedidoRequest.getCodigoEAN())
                .producto(pedidoRequest.getNombreProducto())
                .cedula(pedidoRequest.getNumDocumento())
                .direccion(pedidoRequest.getDireccion())
                .build();

        try {
            // Crear envelope SOAP completo
            String body = xmlMapper.writeValueAsString(soapRequest);

            return """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
                   <soapenv:Header/>
                   <soapenv:Body>
                      <env:EnvioPedidoAcme>
                         %s
                      </env:EnvioPedidoAcme>
                   </soapenv:Body>
                </soapenv:Envelope>
                """.formatted(body);

        } catch (Exception e) {
            throw new RuntimeException("Error transformando JSON a XML", e);
        }
    }
}