import java.util.ArrayList;

public class Cinema {
    private ArrayList<Movie> movies;
    private ArrayList<Viewer> viewers;

    public Cinema() {
        movies = new ArrayList<>();
        viewers = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void addViewer(Viewer viewer) {
        viewers.add(viewer);
    }

    public void showAllMovies() {
        for (Movie m : movies) {
            m.showInfo();
        }
    }

    public void showAllViewers() {
        for (Viewer v : viewers) {
            v.showInfo();
        }
    }

    // 🔍 поиск (обязательное требование)
    public Movie findMovieById(int id) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    // 🔍 фильтрация
    public void filterByGenre(String genre) {
        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                m.showInfo();
            }
        }
    }
}