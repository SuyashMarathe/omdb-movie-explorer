const API_BASE = "http://localhost:8080/api/movies";

function searchMovies() {
    const title = document.getElementById("searchInput").value;
    const resultsDiv = document.getElementById("results");
    const detailsDiv = document.getElementById("details");

    if (!title) return;

    resultsDiv.innerHTML = "🔄 Loading...";
    detailsDiv.innerHTML = "";

    fetch(`${API_BASE}/search?title=${title}`)
        .then(res => {
            if (!res.ok) {
                throw new Error("Failed to fetch movies");
            }
            return res.json();
        })
        .then(data => {
            resultsDiv.innerHTML = "";

            if (!data.Search) {
                resultsDiv.innerHTML = "❌ No results found";
                return;
            }

            data.Search.forEach(movie => {
                const card = document.createElement("div");
                card.className = "card";
                card.innerHTML = `
                    <img
                      src="${movie.Poster !== "N/A" ? movie.Poster : "assets/no-image.png"}"
                      onerror="this.onerror=null;this.src='assets/no-image.png';"
                    />
                    <h4>${movie.Title}</h4>
                    <p>${movie.Year}</p>
                `;
                card.onclick = () => loadDetails(movie.imdbID);
                resultsDiv.appendChild(card);
            });
        })
        .catch(err => {
            resultsDiv.innerHTML = "⚠️ Error fetching data. Please try again.";
        });
}

function loadDetails(imdbId) {
    fetch(`${API_BASE}/${imdbId}`)
        .then(res => res.json())
        .then(movie => {
            const detailsDiv = document.getElementById("details");
            detailsDiv.innerHTML = `
                <h2>${movie.Title}</h2>
                <p><strong>Director:</strong> ${movie.Director}</p>
                <p><strong>Actors:</strong> ${movie.Actors}</p>
                <p><strong>Plot:</strong> ${movie.Plot}</p>
                <p><strong>IMDB Rating:</strong> ${movie.imdbRating}</p>
            `;
        });
}