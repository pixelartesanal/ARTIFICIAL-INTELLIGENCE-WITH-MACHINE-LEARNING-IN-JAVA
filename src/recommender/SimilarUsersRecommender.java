package recommender;

import models.User;
import models.Movie;

import java.util.*;

public class SimilarUsersRecommender {

    public static double similarity(User a, User b) {
        double sum = 0;
        for (int movieId : a.getRatings().keySet()) {
            if (b.getRatings().containsKey(movieId)) {
                sum += (a.getRatings().get(movieId) - b.getRatings().get(movieId)) * 
                       (a.getRatings().get(movieId) - b.getRatings().get(movieId));
            }
        }
        return 1 / (1 + Math.sqrt(sum)); // distancia euclideana invertida
    }

    public static List<Movie> recommend(User target, List<User> users, List<Movie> movies) {
        Map<Movie, Double> scores = new HashMap<>();

        for (User other : users) {
            if (other.getId() == target.getId()) continue;

            double sim = similarity(target, other);

            for (var entry : other.getRatings().entrySet()) {
                int movieId = entry.getKey();
                double rating = entry.getValue();

                Movie movie = movies.stream()
                        .filter(m -> m.getId() == movieId)
                        .findFirst()
                        .orElse(null);

                if (movie != null && !target.getRatings().containsKey(movieId)) {
                    scores.put(movie, scores.getOrDefault(movie, 0.0) + sim * rating);
                }
            }
        }

        List<Movie> result = new ArrayList<>(scores.keySet());
        result.sort((a, b) -> Double.compare(scores.get(b), scores.get(a)));

        return result;
    }
}
