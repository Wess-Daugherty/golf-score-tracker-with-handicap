import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tracks one golfer's saved courses and the scores they've entered,
 * and calculates their "handicap index".
 *
 * A handicap index is a number that represents how many strokes one needs on average to play at a par level. A normal number indicates a player
 *  who will recieve strokes when playing against a scratch golfer, while a "plus" handicap indicates a player who is better than scratch and will give strokes to a scratch golfer.
 *  when a player is "given" strokes, it means they are given a one stroke better score on their handicap's number of holes.
 *  for instance a player with a 5 handicap playing against a scratch golfer will be given 5 strokes, one on each of the 5 hardest holes. This will turn a score of 5 to 4, 4 to 3, and so on.
 * 
 */
public class Player {
    // Courses the player has added via the menu (option 2).
    private final List<Course> courses = new ArrayList<>();
    // Each entry is the score differential of one recorded round (option 3).
    private final List<Double> differentials = new ArrayList<>();
    private boolean plus = false;

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addScore(Course course, int score) {
        differentials.add(course.differential(score));
    }

    public boolean hasRounds() {
        return !differentials.isEmpty();
    }
    public boolean isPlus() {
        return plus;
    }

    /**
     * Calculates the Handicap Index using the official USGA method:
     *
     *   1. Use only the most recent rounds (capped at 20).
     *   2. Sort the differentials from best (lowest) to worst.
     *   3. Average the best half of them (or all of them if the player has
     *      recorded fewer than 20 rounds).
     *   4. Multiply by 0.96, the standard USGA multiplier
     *
     * The result may be negative: that is a "plus" handicap for players
     * better than scratch. (confusing i know)
     *
     * Returns 0.0 when there are no rounds yet.
     */
    public double getHandicap() {
        if (differentials.isEmpty()) {
            plus = false;
            return 0.0;
        }

        // copy so we don't mutate the stored history, then keeponly the last 20 entries
        List<Double> recent = new ArrayList<>(differentials);
        if (recent.size() > 20) {
            recent = recent.subList(recent.size() - 20, recent.size());
        }

        // sort low to high
        Collections.sort(recent);

        // average the best half of the top 20 scores (or all of them if fewer than 20 rounds are entered).
        int bestCount = Math.min(8, recent.size());
        double sum = 0.0;
        for (int i = 0; i < bestCount; i++) {
            sum += recent.get(i);
        }

        // apply the 0.96 multiplier.
        double index = (sum / bestCount) * 0.96;

        // Round to one decimal place, which is how handicap indexes are
        double rounded = Math.round(index * 10.0) / 10.0;

        // A better than scratch player produces a negative index, so we set plus to true if negative
        plus = rounded < 0;

        return rounded;
    }
}

