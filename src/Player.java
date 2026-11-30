import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private final List<Course> courses = new ArrayList<>();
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

    public double getHandicap() {
        if (differentials.isEmpty()) {
            plus = false;
            return 0.0;
        }

        List<Double> recent = new ArrayList<>(differentials);
        if (recent.size() > 20) {
            recent = recent.subList(recent.size() - 20, recent.size());
        }

        Collections.sort(recent);

        int bestCount = Math.min(8, recent.size());
        double sum = 0.0;
        for (int i = 0; i < bestCount; i++) {
            sum += recent.get(i);
        }

        double index = (sum / bestCount) * 0.96;

        double rounded = Math.round(index * 10.0) / 10.0;

        plus = rounded < 0;

        return rounded;
    }
}
