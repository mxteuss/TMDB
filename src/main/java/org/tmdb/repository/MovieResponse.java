package org.tmdb.repository;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.tmdb.model.Movie;
import java.util.List;
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieResponse {

    private Integer page;
    private List<Movie> results;
    private Integer total_pages;
    private Integer total_results;
}
