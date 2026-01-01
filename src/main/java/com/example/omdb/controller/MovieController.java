package com.example.omdb.controller;

import com.example.omdb.client.OmdbClient;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final OmdbClient omdbClient;

    public MovieController(OmdbClient omdbClient) {
        this.omdbClient = omdbClient;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return omdbClient.searchByTitle(title);
    }

    @GetMapping("/{imdbId}")
    public String getById(@PathVariable String imdbId) {
        return omdbClient.getMovieByImdbId(imdbId);
    }
}
