import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Tarea32 {
    public static void main (String[] args) {
        List<String> paginas = new ArrayList<>();

        HttpClient cliente = HttpClient.newHttpClient();

        Scanner tecaldo = new Scanner(System.in);

        System.out.println("Escribe la URL: ");
        String url1 = tecaldo.nextLine().trim();
        paginas.add(url1);

        System.out.println("Ahora Escribe la segunda URL: ");
        String url2 = tecaldo.nextLine().trim();
        paginas.add(url2);

        String MasRapida = "";
        double mejorTiempo = 0;

        String MasContenido = "";
        int mayorContenido = 0;

        for (String url : paginas) {
            try {
                HttpRequest peticion = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .timeout(Duration.ofSeconds(4))
                        .build();

                long SumaTiempo = 0;
                int contenido = 0;
                double mediaTiempo = 0;

                for (int i = 0; i < 3; i++) {
                    long inicio = System.nanoTime();
                    HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
                    long fin = System.nanoTime();

                    SumaTiempo += (fin - inicio);
                    contenido = respuesta.body().length();

                }

                mediaTiempo = (SumaTiempo / 3.0) / 1_000_000.0;

                if (MasRapida.isEmpty() || mediaTiempo < mejorTiempo) {
                    mejorTiempo = mediaTiempo;
                    MasRapida = url;
                }
                if (MasContenido.isEmpty() || contenido > mayorContenido) {
                    mayorContenido = contenido;
                    MasContenido = url;
                }

            } catch (Exception e) {
                System.out.println("La web " + url + " no responde y no se tendrá en cuenta.");
            }
        }
            if (!MasRapida.isEmpty()) {
                System.out.println("La web más rápida ha sido: " + MasRapida+" Con un tiempo de:"+ mejorTiempo);
                System.out.println("La web con más contenido ha sido:"+  MasContenido +" caracteres: "+ mayorContenido);
            } else {
                System.out.println("Ninguna de las dos webs respondieron");
            }





        }


    }

