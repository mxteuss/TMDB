package org.tmdb.controller;



import com.fasterxml.jackson.databind.ObjectMapper;
import org.tmdb.model.Movie;
import org.tmdb.repository.MovieResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static java.net.http.HttpClient.newHttpClient;

public class Controller {


    public Controller() throws IOException, InterruptedException {
        HttpClient httpCLient = newHttpClient();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.themoviedb.org/3/movie/now_playing?language=en-US&page=1"))
                .header("accept", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIxOWY5MzExNjdmZmJiOWVlYjUxYmM2NjYwYTg0MGRmMyIsIm5iZiI6MTc1NzAxNTMyOS42MSwic3ViIjoiNjhiOWVkMjFkMTRiNWM4YjgyOWJiNjY3Iiwic2NvcGVzIjpbImFwaV9yZWFkIl0sInZlcnNpb24iOjF9.cgOZZKQvbH4KEoUQR6EUBmDee3mgBILFHf3jlL_Vgdk")
                .method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = httpCLient.send(httpRequest, HttpResponse.BodyHandlers.ofString());


        ObjectMapper objectMapper = new ObjectMapper();
        MovieResponse movieResponse = objectMapper.readValue(response.body(), MovieResponse.class);

        for (Movie movie : movieResponse.getResults()){
            System.out.println("Tittle : " + movie.getTitle());
            System.out.println("Date: " + movie.getReleaseDate());
            System.out.println("Is adult: " + movie.getIsAdult());
            System.out.println("Sinopse: " +movie.getOverview());
            System.out.println("Poster: " + movie.getPoster());
            System.out.println("--------------------------------");
        }
    }
}
