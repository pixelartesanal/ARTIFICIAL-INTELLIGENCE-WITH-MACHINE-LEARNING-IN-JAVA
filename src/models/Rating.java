package models;

public class Rating {
    private int userId;
    private int movieId;
    private double score;

    public Rating(int userId, int movieId, double score) {
        this.userId = userId;
        this.movieId = movieId;
        this.score = score;
    }

    public int getUserId() { return userId; }
    public int getMovieId() { return movieId; }
    public double getScore() { return score; }
}
