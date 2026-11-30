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
