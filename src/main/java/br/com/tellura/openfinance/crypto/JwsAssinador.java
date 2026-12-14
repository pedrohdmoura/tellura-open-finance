package br.com.tellura.openfinance.crypto;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;

/** Assina as respostas das APIs com PS256 (RSA-2048, clássico, vulnerável a computador quântico). */
public final class JwsAssinador {

    private final RSAKey chave;

    public JwsAssinador() throws JOSEException {
        this.chave = new RSAKeyGenerator(2048).keyID("tellura-of-demo").generate();
    }

    public String assinar(String corpoJson) throws JOSEException {
        JWSObject jws = new JWSObject(new JWSHeader.Builder(JWSAlgorithm.PS256).keyID(chave.getKeyID()).build(),
                new Payload(corpoJson));
        jws.sign(new RSASSASigner(chave));
        return jws.serialize();
    }
}
