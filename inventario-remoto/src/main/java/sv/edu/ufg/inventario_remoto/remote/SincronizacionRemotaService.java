package sv.edu.ufg.inventario_remoto.remote;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import sv.edu.ufg.inventario_remoto.model.Producto;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class SincronizacionRemotaService {

    private final RestTemplate restTemplate;

    @Value("${central.base-url:http://localhost:9090}")
    private String baseUrl;

    // credenciales para autenticación básica
    @Value("${central.auth.user:admin}")
    private String username;

    @Value("${central.auth.pass:1234}")
    private String password;

    public SincronizacionRemotaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void enviarProducto(Producto producto) {
        String url = baseUrl + "/api/remoto/productos";
        try {
            // Construcción del header con autenticación básica
            String auth = username + ":" + password;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));

            HttpHeaders headers = new HttpHeaders();
            headers.add("Authorization", "Basic " + encodedAuth);
            headers.add("Content-Type", "application/json");

            HttpEntity<Producto> request = new HttpEntity<>(producto, headers);

            ResponseEntity<Producto> response = restTemplate.postForEntity(url, request, Producto.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("✅ Sincronizado con central: " + producto.getNombre());
            } else {
                System.err.println("⚠️ Central respondió con código: " + response.getStatusCode());
            }

        } catch (Exception e) {
            System.err.println("⚠️ Error al sincronizar con central: " + e.getMessage());
        }
    }
}
