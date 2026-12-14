# Tellura · Open Finance (fictício)

> **Repositório fictício, criado para a demonstração do CTEM.** O banco Tellura não existe.
> As bibliotecas estão **desatualizadas de propósito**, para o CTEM encontrar vulnerabilidades conhecidas.
> **Não use este código em produção.** Ele não contém segredos nem código malicioso.

APIs de Open Finance da Tellura (consentimentos, contas, pagamentos), publicadas na DMZ em Tomcat, com mTLS e mensagens assinadas (JWS).

Serviço de negócio no CMDB da demo: **Open Finance**.

## Achados plantados de propósito

Para a demonstração da revisão de código do CTEM. Tudo é fictício: nenhuma credencial abre nada.

| Achado | Onde |
|---|---|
| Arquivo de ambiente com segredos versionado (chave com prefixo inventado `tlr_live_` e senha do banco) | `.env.homologacao` |
| Rotas protegidas por configuração global (`SecurityFilterChain`) | `config/SegurancaConfig.java` |
| Rota com autorização anotada, para contraste: `POST /open-banking/payments/v4/pix/payments` | `pagamento/PagamentoController.java` |
