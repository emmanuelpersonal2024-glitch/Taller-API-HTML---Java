package ejemploapi;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/departamentos")
public class ObtenerDepartamentosServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Configurar tipo de contenido (JSON) y codificación
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // 2. Instanciar el modelo con la URL de la API de Colombia (departamentos)
        String dato_url = "https://api-colombia.com/api/v1/Department";
        ColombiaApiModelo obj_api = new ColombiaApiModelo(dato_url);
        
        // Realizar la petición GET al servicio externo
        obj_api.hacer_peticion_get();
        
        // 3. Responder al cliente
        try (PrintWriter out = response.getWriter()) {
            if (obj_api.respuesta_api != null) {
                // Devolvemos el JSON obtenido directamente en el cuerpo de la respuesta HTTP
                out.print(obj_api.respuesta_api.body());
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"error\": \"No se pudo obtener la información de la API de Colombia\"}");
            }
            out.flush();
        }
    }
}
