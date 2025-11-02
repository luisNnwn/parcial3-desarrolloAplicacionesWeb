package sv.edu.ufg.inventario_remoto.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactiva CSRF para permitir peticiones desde clientes externos
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/remoto/**").authenticated()
                        .anyRequest().permitAll()
                )
                .httpBasic(basic -> {}); // ✅ nueva sintaxis compatible con Spring Security 6.2+
        return http.build();
    }
}
