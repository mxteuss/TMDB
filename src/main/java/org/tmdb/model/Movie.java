package org.tmdb.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)

public class Movie {
    private String title;
    @JsonProperty("adult")
    private Boolean isAdult;
    @JsonProperty("release_date")
    private String releaseDate;
    private String overview;
    @JsonProperty("poster_path")
    private String poster;
}
