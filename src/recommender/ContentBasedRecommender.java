package recommender;

import models.Movie;
import models.User;

import java.util.*;

public class ContentBasedRecommender {

    public static List<Movie> recommend(User user, List<Movie> movies) {
        Map<String, Integer> genreCount = new HashMap<>();

        for (var entry : user.getRatings().entrySet()) {
            if (entry.getValue() >= 4.0) {
                Movie m = movies.stream().filter(x -> x.getId() == entry.getKey()).findFirst().orElse(null);
                if (m == null) continue;

                for (String g : m.getGenres()) {
                    genreCount.put(g, genreCount.getOrDefault(g, 0) + 1);
                }
            }
        }

        List<Movie> recommendation = new ArrayList<>(movies);

        recommendation.sort((a, b) ->
                Integer.compare(
                        scoreMovie(b, genreCount),
                        scoreMovie(a, genreCount)
                ));

        return recommendation;
    }

    private static int scoreMovie(Movie movie, Map<String, Integer> profile) {
        int score = 0;
        for (String g : movie.getGenres()) {
            score += profile.getOrDefault(g, 0);
        }
        return score;
    }
}
