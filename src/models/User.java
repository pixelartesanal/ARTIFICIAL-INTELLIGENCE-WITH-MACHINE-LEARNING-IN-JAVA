package models;

import java.util.HashMap;
import java.util.Map;

public class User {
    private int id;

    // movieId -> rating
    private Map<Integer, Double> ratings;

    public User(int id) {
        this.id = id;
        this.ratings = new HashMap<>();
    }

    public int getId() { return id; }

    public void addRating(int movieId, double rating) {
        ratings.put(movieId, rating);
    }

    public Map<Integer, Double> getRatings() {
        return ratings;
    }
}
