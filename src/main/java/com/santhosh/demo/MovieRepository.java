package com.santhosh.demo;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
public class MovieRepository {

    private final List<Movie> movies = List.of(
            new Movie(1L, "Master", 8.8),
            new Movie(2L, "Ghilli", 4.0),
            new Movie(3L, "Polladavan", 9.0),
            new Movie(4L, "Maanadu", 8.0)
    );

    @Nullable
    public Movie findByName(String name) {
        return movies.stream()
                .filter(movie -> movie.name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Movie> findAll() {
        return movies.stream()
                .filter(Objects::nonNull)
                .toList();
    }


}
