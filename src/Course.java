/**
 * course helper class for the tracker.
 *
 * golf background (for readers unfamiliar with the sport):
 *  - "Course rating" is the number of strokes a scratch (zero-handicap)
 *    golfer is expected to shoot on that course. It can have a decimal,
 *    e.g. 71.4.
 *  - "Slope rating" measures how much harder the course is for a
 *    bogey-level golfer compared to a scratch golfer. where 113 is defined as the "average"/
 *    standard difficulty.
 * these two numbers let us convert a raw score into a value used to make a handicap index that is easily compared
 *   with those who play one vastly different courses.
 */
public class Course {
    private String name;
    private int slopeRating;
    private double courseRating;

    public Course(String name, int slopeRating, double courseRating) {
        this.name = name;
        this.slopeRating = slopeRating;
        this.courseRating = courseRating;
    }

    public String getName() {
        return this.name;
    }

    public int getSlopeRating() {
        return this.slopeRating;
    }

    public double getCourseRating() {
        return this.courseRating;
    }

    /**
     * Computes the score differential
     *
     * this is a value used to create the handicap index, which takes into account the difficulty of the course and the player's score.
     *  the formula is (113 / slope) * (score - courseRating)
     */
    public double differential(int score) {
        if (slopeRating <= 0) {
            return 0.0;
        }
        return (113.0 / slopeRating) * (score - courseRating);
    }

    
    @Override
    public String toString() {
        return name + " (slope " + slopeRating + ", rating " + courseRating + ")";
    }
}

