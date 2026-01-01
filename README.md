# OMDB Movie Explorer

OMDB Movie Explorer is a Java-based backend application with a lightweight frontend
that allows users to search for movies and view detailed information using the
public OMDB API.

This project demonstrates backend API design, external API integration, caching,
and frontend consumption of RESTful services.

------------------------------------------------

## Tech Stack

### Backend
- Java 17
- Spring Boot
- RESTful APIs
- In-memory caching (ConcurrentHashMap)

### Frontend
- HTML
- CSS
- Vanilla JavaScript

-----------------------------------------------

## Project Structure

omdb-movie-explorer/
├── src/
│ ├── main/
│ │ ├── java/com/example/omdb/
│ │ │ ├── controller/
│ │ │ ├── client/
│ │ │ └── cache/
│ │ ├── resources/
│ │ │ └── application.properties
│ │ └── frontend/
│ │ ├── index.html
│ │ ├── style.css
│ │ └── script.js
├── pom.xml
├── .gitignore
└── README.md


> Note: The frontend is placed inside the `src/main/frontend` directory and consumes
the backend APIs running on localhost.

-----------------------------------------------

## Backend API Endpoints

- Search movies by title  
GET /api/movies/search?title=Inception
- Get movie details by IMDb ID  
GET /api/movies/{imdbId}


-----------------------------------------------

## Cache Design

- In-memory cache implemented using `ConcurrentHashMap`
- Cache expiry: **10 minutes**
- Maximum cache size: **100 entries**
- Oldest entries are evicted when max size is reached
- Cache hit logging added for observability

This reduces redundant calls to the OMDB API and improves performance.

-----------------------------------------------

## How to Run the Project

### Prerequisites
- Java 17 installed
- Maven installed (or use Maven Wrapper)
- OMDB API Key (free)

-----------------------------------------------

### Step 1: Clone the Repository


git clone https://github.com/<your-username>/omdb-movie-explorer.git
cd omdb-movie-explorer

### Step 2: Configure OMDB API Key

Create a file:

src/main/resources/application.properties


Add the following:

omdb.api.key=YOUR_OMDB_API_KEY
omdb.api.url=https://www.omdbapi.com/


The API key is not committed to version control for security reasons.

### Step 3: Run the Backend

Using Maven:

mvn spring-boot:run


Or using Maven Wrapper:

./mvnw spring-boot:run


The backend will start at:

http://localhost:8080

### Step 4: Run the Frontend

Navigate to:

src/main/frontend/


Open index.html in a web browser

Ensure the backend is running before searching

-----------------------------------------------
- Frontend Features
Search movies by title
Display results in a grid layout
View detailed movie information
Loading and error handling
Local fallback image for missing or broken posters

-Enhancements Added
In memory caching with expiry and max size
Cache hit logging for performance observation
Loading state and error handling in UI
Local fallback handling for broken or missing poster images
Clean separation of controller, client, and cache layers

-Security Considerations
OMDB API key is stored in configuration files
Sensitive files are excluded using .gitignore

-Future Improvements
Redis-based caching
Pagination support
Persistent favorites feature
Authentication and authorization
Improved UI styling
