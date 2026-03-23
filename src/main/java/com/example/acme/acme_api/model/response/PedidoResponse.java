package com.example.acme.acme_api.model.response;

// model/response/PedidoResponse.java (JSON Output)

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {
    private String codigoEnvio;
    private String estado;
}
