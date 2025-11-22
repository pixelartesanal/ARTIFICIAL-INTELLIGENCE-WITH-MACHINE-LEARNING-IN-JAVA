package main;

import java.util.*;
import models.*;
import recommender.*;

public class Main {
    public static void main(String[] args) {

        List<Movie> movies = List.of(
                new Movie(1, "Interstellar", List.of("Sci-Fi", "Drama")),
                new Movie(2, "John Wick", List.of("Action")),
                new Movie(3, "The Notebook", List.of("Romance", "Drama")),
                new Movie(4, "Avengers", List.of("Action", "Sci-Fi"))
        );

        User u1 = new User(1);
        u1.addRating(1, 5);
        u1.addRating(3, 2);

        User u2 = new User(2);
        u2.addRating(1, 4);
        u2.addRating(2, 5);

        User u3 = new User(3);
        u3.addRating(3, 4);
        u3.addRating(4, 5);

        List<User> users = List.of(u1, u2, u3);

        System.out.println("=== Recomendación por Usuarios Similares ===");
        SimilarUsersRecommender.recommend(u1, users, movies)
                .forEach(System.out::println);

        System.out.println("\n=== Recomendación Basada en Contenido ===");
        ContentBasedRecommender.recommend(u1, movies)
                .forEach(System.out::println);

        System.out.println("\n=== Recomendación con Árbol de Decisión ===");
        DecisionTreeRecommender.recommend(u1, movies)
                .forEach(System.out::println);

        System.out.println("\n=== Recursividad ===");
        RecursiveNavigator.printListRecursive(movies, 0);
    }
}
