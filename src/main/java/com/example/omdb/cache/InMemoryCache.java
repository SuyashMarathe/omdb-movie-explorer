package com.example.omdb.cache;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class InMemoryCache {

    private static final long EXPIRY_TIME_MS = 10 * 60 * 1000; // 10 minutes
    private static final int MAX_SIZE = 100;

    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<>();

    private static final Logger logger = LoggerFactory.getLogger(InMemoryCache.class);

    public String get(String key) {
        CacheEntry entry = cache.get(key);

        if (entry == null) {
            return null;
        }

        if (isExpired(entry)) {
            cache.remove(key);
            logger.info("Cache expired for key: {}", key);
            return null;
        }

        logger.info("Cache hit for key: {}", key);
        return entry.getData();
    }

    public void put(String key, String value) {
        if (cache.size() >= MAX_SIZE) {
            evictOldest();
        }
        cache.put(key, new CacheEntry(value));
    }

    private boolean isExpired(CacheEntry entry) {
        return System.currentTimeMillis() - entry.getTimestamp() > EXPIRY_TIME_MS;
    }

    private void evictOldest() {
        String oldestKey = cache.entrySet().stream()
                .min((e1, e2) -> Long.compare(
                        e1.getValue().getTimestamp(),
                        e2.getValue().getTimestamp()))
                .map(Map.Entry::getKey)
                .orElse(null);

        if (oldestKey != null) {
            cache.remove(oldestKey);
        }
    }
}