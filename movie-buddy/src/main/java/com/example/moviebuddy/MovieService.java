package com.example.moviebuddy;

public interface MovieService {
    Answer askQuestion(Question question);
    MovieDetails getMovieDetails(Question question);
}