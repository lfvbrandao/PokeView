package test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
// import com.google.gson.GsonBuilder;
// import java.nio.file.Files;
// import java.nio.file.Path;

class Main {
    public static void main(String[] args) {
        // Inicializações
        HttpClient client = HttpClient.newHttpClient();

        String api = "https://pokeapi.co/api/v2/pokemon/";
        String[] nomes = new String[1025];
        
        for (int i = 1; i <= nomes.length; i++) {
            api = "https://pokeapi.co/api/v2/pokemon/" + i;
            System.out.println(api);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(api))
                    .GET()
                    .build();

            HttpResponse<String> response = null;
            Gson gson = new Gson();
            PokemonDTO pokemon = null;

            // Início do código
            try {
                response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() == 200) {
                    pokemon = gson.fromJson(response.body(), PokemonDTO.class);
                }
            } catch (IOException e) {
                System.err.println("Request or file write failed: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Request was interrupted");
            }

            nomes[i-1] = pokemon.name;

            switch (i) {
                case 256:
                    System.out.println("25%");
                    break;
                case 512:
                    System.out.println("50%");
                    break;
                case 768:
                    System.out.println("75%");
                    break;
                case 1025:
                    System.out.println("100%");
                    break;
                default:
                    break;
            }
        }

        String caminho = ("pokemons.txt");

        System.out.println("o caminho é: " + caminho);

        CriarArquivo(nomes, caminho, nomes.length);



        // System.out.println(nomes[637]);

        // List<PokeList> pokelist;

        // Debug
        // System.out.println("ID: " + pokemon.id + "\nNome: " + pokemon.name);
        // System.out.println(pokemon.sprites.front_default);
    }

    public static void CriarArquivo(String nomes[], String caminho, int n) {
        System.out.println("Começou a criar o arquivo");
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(caminho))) {
            for(int i=0; i < n; i++) {
                if(i < n-1) writer.write(nomes[i] + "\n");
                else writer.write(nomes[i]);
            }
            System.out.println("Arquivo criado com sucesso. Nome do arquivo: " + caminho);
        } catch(IOException e) {
            System.err.println("Erro na escrita: " + e.getMessage());
        }
    }

    public record PokemonDTO(int id, String name, int height, int weight, Sprites sprites) {
    }

    public record Sprites(String front_default) {
    }

    public record PokeList(String name, int id) {
    }
}