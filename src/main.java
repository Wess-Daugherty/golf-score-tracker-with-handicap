import java.util.List;

public class main {
    public static void main(String[] args) {
        IO.println("Welcome to the Handicap Tracker!");

        // create player object.
        Player player = new Player();

        // Get the first menu choice
        int response = menu();

        // 4 exits, so keep looping until the user chooses 4
        while (response != 4) {
            switch (response) {
                case 1 -> showHandicap(player);
                case 2 -> addCourse(player);
                case 3 -> inputScore(player);
                // menu() already validates the range, so this is just a
                // defensive fallback.
                default -> IO.println("Not an option");
            }
        
            response = menu();
        }

        IO.println("Goodbye!");
    }

    /**
     * Prints the menu and keeps asking until the user enters a whole
     * number between 1 and 4.
     */
    private static int menu() {
        while (true) {
            try {
                int response = Integer.parseInt(IO.readln(
                    "Would you like to:\n"
                    + "[1] see handicap\n"
                    + "[2] input course\n"
                    + "[3] input score\n"
                    + "[4] exit\n"));
                if (response > 4 || response < 1) {
                    IO.println("Number must be between 1 and 4");
                } else {
                    return response;
                }
            } catch (NumberFormatException e) {
                IO.println("Not an option");
            }
        }
    }

    // prints handicap
    private static void showHandicap(Player player) {
        // check if player has rounds
        if (!player.hasRounds()) {
            IO.println("No rounds recorded yet. Add a course and a score first.");
            return;
        }
        
        double handicap = player.getHandicap();
        if (player.isPlus()) {
            IO.println("Your handicap index is +" + Math.abs(handicap));
        } else {
            IO.println("Your handicap index is " + handicap);
        }
    }

    /**
     * collect a new course's details and save it.
     */
    private static void addCourse(Player player) {
        try {
            String name = IO.readln("Course name:");
            int slopeRating = Integer.parseInt(IO.readln("Slope rating (e.g. 113):"));
            double courseRating = Double.parseDouble(IO.readln("Course rating (e.g. 71.4):"));

            // Both ratings must be positive; a non-positive slope would
            // also cause a divide-by-zero in the differential formula.
            if (slopeRating <= 0 || courseRating <= 0) {
                IO.println("Slope and course rating must be positive numbers.");
                return;
            }
            player.addCourse(new Course(name, slopeRating, courseRating));
            IO.println("Added course " + name);
        } catch (NumberFormatException e) {
            // Slope/course rating were typed but weren't valid numbers.
            IO.println("Slope and course rating must be numbers.");
        }
    }

    /**
     * record the player's raw score for a round
     */
    private static void inputScore(Player player) {
        List<Course> courses = player.getCourses();

        // we need course stats to create a differential to make a handicap. no course, no stats.
        if (courses.isEmpty()) {
            IO.println("No courses saved yet. Use option [2] to input a course first.");
            return;
        }

        // List courses
        IO.println("Select a course:");
        for (int i = 0; i < courses.size(); i++) {
            IO.println("[" + (i + 1) + "] " + courses.get(i));
        }

        try {
            int choice = Integer.parseInt(IO.readln("Course number:"));
            if (choice < 1 || choice > courses.size()) {
                IO.println("Number must be between 1 and " + courses.size());
                return;
            }
            int score = Integer.parseInt(IO.readln("Score for the round:"));
            if (score <= 0) {
                IO.println("Score must be a positive number.");
                return;
            }
            // Convert index from 1-based to 0-based.
            player.addScore(courses.get(choice - 1), score);
            IO.println("Recorded score " + score + " for " + courses.get(choice - 1).getName());
        } catch (NumberFormatException e) {
            IO.println("Course number and score must be numbers.");
        }
    }
}

