package servlet;

import modelo.Link;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;

// Esta anotación le dice a Tomcat que este servlet responde a /LinkServlet
@WebServlet("/LinkServlet")
public class LinkServlet extends HttpServlet {

    // Carpeta donde se guardarán las imágenes subidas
    private static final String CARPETA_IMAGENES = "imagenes";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Variables para guardar los datos del formulario
        String nombre = "";
        int nivel = 0;
        String armaEquipada = "";
        int stamina = 0;
        int corazones = 0;
        String nombreImagen = "";

        // Ruta real en el servidor donde se guardarán las imágenes
        String rutaCarpeta = getServletContext().getRealPath("") + File.separator + CARPETA_IMAGENES;

        // Crear la carpeta si no existe
        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists()) {
            carpeta.mkdir();
        }

        try {
            // Configurar el manejador de archivos
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);

            // Obtener todos los campos del formulario (incluyendo el archivo)
            List<FileItem> campos = upload.parseRequest(request);

            for (FileItem campo : campos) {

                if (campo.isFormField()) {
                    // Es un campo de texto normal
                    String nombreCampo = campo.getFieldName();
                    String valor = campo.getString("UTF-8");

                    switch (nombreCampo) {
                        case "nombre":       nombre = valor; break;
                        case "nivel":        nivel = Integer.parseInt(valor); break;
                        case "armaEquipada": armaEquipada = valor; break;
                        case "stamina":      stamina = Integer.parseInt(valor); break;
                        case "corazones":    corazones = Integer.parseInt(valor); break;
                    }

                } else {
                    // Es el archivo (imagen)
                    nombreImagen = campo.getName(); // nombre del archivo
                    if (!nombreImagen.isEmpty()) {
                        File archivoDestino = new File(rutaCarpeta + File.separator + nombreImagen);
                        campo.write(archivoDestino); // guardar el archivo en el servidor
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear el objeto Link (el poderDeAtaque se calcula dentro del constructor)
        Link link = new Link(nombre, nivel, armaEquipada, stamina, corazones, CARPETA_IMAGENES + "/" + nombreImagen);

        // Guardar el objeto en el request para enviarlo al JSP
        request.setAttribute("link", link);

        // Redirigir al JSP de resultado
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }
}