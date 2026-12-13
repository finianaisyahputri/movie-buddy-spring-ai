package com.example.moviebuddy;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AskController {

    private final MovieService movieService;

    public AskController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping(path = "/ask", produces = "application/json")
    public Answer ask(@RequestBody Question question) {
        return movieService.askQuestion(question);
    }

    @PostMapping(path = "/movie-details", produces = "application/json")
    public MovieDetails getMovieDetails(@RequestBody Question question) {
        return movieService.getMovieDetails(question);
    }
}