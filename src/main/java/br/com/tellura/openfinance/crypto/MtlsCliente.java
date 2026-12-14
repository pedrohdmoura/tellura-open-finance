package br.com.tellura.openfinance.crypto;

import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

/**
 * Cliente mTLS para o diretório do Open Finance. Troca de chave só com grupos clássicos
 * (x25519 e secp256r1); o certificado do cliente é RSA-2048 e vem do cofre em produção.
 */
public final class MtlsCliente {

    private MtlsCliente() {}

    public static CloseableHttpClient novo() throws GeneralSecurityException {
        System.setProperty("jdk.tls.namedGroups", "x25519,secp256r1");
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        return HttpClients.custom().setSSLContext(ctx).build();
    }
}
