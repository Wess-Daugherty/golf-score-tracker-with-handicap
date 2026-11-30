import java.util.ArrayList;
public class Course {
    private static ArrayList<Course> courses = new ArrayList<>();
    private String name;
    private int slope;
    private int slopeRating;
    private int scoreDiff;  // actual value put into list of last 20 rounds

    public Course(String name, int slope, int slopeRating) {
        this.name = name;
        this.slope = slope;
        this.slopeRating = slopeRating;
    }

    public String getName() {
        return this.name;
    }
    public int getSlope() {
        return this.slope;
    }
    public int getSlopeRating() {
        return this.slopeRating;
    }
    public ArrayList<Course> getCourses() {
        return courses;
    }
}