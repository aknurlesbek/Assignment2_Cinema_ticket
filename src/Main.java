import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // ===== DATA POOL =====
        ArrayList<Movie> movies = new ArrayList<>();
        ArrayList<Viewer> viewers = new ArrayList<>();

        movies.add(new Movie(1, "Dune", "Sci-Fi"));
        movies.add(new Movie(2, "Avatar", "Fantasy"));
        movies.add(new Movie(3, "Dune Part 2", "Sci-Fi"));

        viewers.add(new Viewer(101, "Aruzhan", 18));
        viewers.add(new Viewer(102, "Dias", 17));
        viewers.add(new Viewer(103, "Aruzhan", 19));

        // ===== CINEMA =====
        Cinema cinema = new Cinema();

        for (Movie m : movies) {
            cinema.addMovie(m);
        }

        for (Viewer v : viewers) {
            cinema.addViewer(v);
        }

        // ===== OUTPUT =====
        System.out.println("=== Movies ===");
        cinema.showAllMovies();

        System.out.println("\n=== Viewers ===");
        cinema.showAllViewers();

        // ===== EQUALS TEST =====
        System.out.println("\n=== Equals test ===");
        System.out.println("movie1 equals movie3: " + movies.get(0).equals(movies.get(2)));
        System.out.println("viewer1 equals viewer3: " + viewers.get(0).equals(viewers.get(2)));

        // ===== SCANNER =====
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter movie id to search: ");
        int id = sc.nextInt();

        Movie foundMovie = cinema.findMovieById(id);
        if (foundMovie != null) {
            System.out.println("Found movie:");
            foundMovie.showInfo();
        } else {
            System.out.println("Movie not found");
        }

        System.out.println("\nMovies with genre Sci-Fi:");
        cinema.filterByGenre("Sci-Fi");

        sc.close();
    }
}