package br.com.tellura.openfinance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/** Toda rota da API exige um token válido do diretório (configuração global, fictícia). */
@Configuration
public class SegurancaConfig {

    @Bean
    public SecurityFilterChain filtro(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .oauth2ResourceServer(oauth -> oauth.jwt());
        return http.build();
    }
}
