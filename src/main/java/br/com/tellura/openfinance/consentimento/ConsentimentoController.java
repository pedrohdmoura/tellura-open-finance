package br.com.tellura.openfinance.consentimento;

import java.time.OffsetDateTime;
import java.util.UUID;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/** Criação de consentimentos (fictício). */
@RestController
public class ConsentimentoController {

    @PostMapping("/open-banking/consents/v3/consents")
    public Consentimento criar(@RequestBody PedidoConsentimento pedido) {
        return new Consentimento("urn:tellura:" + UUID.randomUUID(), "AWAITING_AUTHORISATION",
                OffsetDateTime.now(), pedido.permissoes());
    }

    public record PedidoConsentimento(String cpf, java.util.List<String> permissoes) {}

    public record Consentimento(String consentId, String status, OffsetDateTime criadoEm, java.util.List<String> permissoes) {}
}
