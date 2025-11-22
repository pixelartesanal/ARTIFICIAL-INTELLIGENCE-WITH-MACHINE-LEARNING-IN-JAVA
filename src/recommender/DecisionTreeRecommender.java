package recommender;

import models.Movie;
import models.User;

import java.util.*;

public class DecisionTreeRecommender {

    public static List<Movie> recommend(User user, List<Movie> movies) {

        List<Movie> result = new ArrayList<>();

        for (Movie m : movies) {
            if (user.getRatings().values().stream().mapToDouble(v -> v).average().orElse(0) >= 3.5) {
                if (m.getGenres().contains("Action") || m.getGenres().contains("Sci-Fi")) {
                    result.add(m);
                }
            } else {
                if (m.getGenres().contains("Drama") || m.getGenres().contains("Comedy")) {
                    result.add(m);
                }
            }
        }

        return result;
    }
}
