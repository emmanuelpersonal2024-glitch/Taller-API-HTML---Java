package ejemploapi;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class ColombiaApiModelo {
    
    private final String api_url;
    public HttpResponse<String> respuesta_api;
    
    public ColombiaApiModelo(String dato_url) {
        this.api_url = dato_url;
        this.respuesta_api = null;
    }
    
    public void hacer_peticion_get() {
        try {
            // Creación del cliente - protocolo HTTP
            HttpClient cliente = HttpClient.newHttpClient();
            
            // Creación de la petición del cliente con cabecera Accept correcta
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(this.api_url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();
            
            this.respuesta_api = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());   
        } catch (IOException | InterruptedException ex) {
            System.out.println("Error en ColombiaApiModelo: " + ex.getMessage());
        }
    } 
}
