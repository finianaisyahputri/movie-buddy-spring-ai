package com.example.moviebuddy;

public record MovieDetails(
        String title,
        String director,
        int releaseYear,
        String genre,
        String synopsis
) {
}
