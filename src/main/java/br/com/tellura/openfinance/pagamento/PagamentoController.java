package br.com.tellura.openfinance.pagamento;

import java.math.BigDecimal;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Iniciação de pagamentos (fictício). */
@RestController
@RequestMapping("/open-banking/payments/v4")
public class PagamentoController {

    @PostMapping("/pix/payments")
    @PreAuthorize("hasAuthority('SCOPE_payments')")
    public Pagamento iniciar(@RequestBody Pedido pedido) {
        return new Pagamento("urn:tellura:pagamento:demo", "RCVD", pedido.valor());
    }

    @GetMapping("/pix/payments/{paymentId}")
    public Pagamento consultar(@PathVariable String paymentId) {
        return new Pagamento(paymentId, "ACSC", BigDecimal.ZERO);
    }

    public record Pedido(String consentId, BigDecimal valor) {}

    public record Pagamento(String paymentId, String status, BigDecimal valor) {}
}
