package com.example.omdb.client;

import com.example.omdb.cache.InMemoryCache;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OmdbClient {

    @Value("${omdb.api.key}")
    private String apiKey;

    @Value("${omdb.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;
    private final InMemoryCache cache;

    public OmdbClient(InMemoryCache cache) {
        this.cache = cache;
        this.restTemplate = new RestTemplate();
    }

    /**
     * Search movies by title
     */
    public String searchByTitle(String title) {
        String cacheKey = "search_" + title.toLowerCase();

        // 1️⃣ Check cache
        String cachedResponse = cache.get(cacheKey);
        if (cachedResponse != null) {
            return cachedResponse;
        }

        // 2️⃣ Call OMDB API
        String url = apiUrl + "?apikey=" + apiKey + "&s=" + title;
        String response = restTemplate.getForObject(url, String.class);

        // 3️⃣ Store in cache
        if (response != null) {
            cache.put(cacheKey, response);
        }

        return response;
    }

    /**
     * Get movie details by IMDb ID
     */
    public String getMovieByImdbId(String imdbId) {
        String cacheKey = "movie_" + imdbId;

        // 1️⃣ Check cache
        String cachedResponse = cache.get(cacheKey);
        if (cachedResponse != null) {
            return cachedResponse;
        }

        // 2️⃣ Call OMDB API
        String url = apiUrl + "?apikey=" + apiKey + "&i=" + imdbId;
        String response = restTemplate.getForObject(url, String.class);

        // 3️⃣ Store in cache
        if (response != null) {
            cache.put(cacheKey, response);
        }

        return response;
    }
}