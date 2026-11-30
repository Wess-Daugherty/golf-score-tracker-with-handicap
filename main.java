public class main {
    public void main() {
        IO.println("Welcome to the Handicap Tracker!");
        int response = 0;
        while (true) {
            try {
                response = Integer.parseInt(IO.readln("Would you like to:\n[1] see handicap\n[2] input course\n[3]input score\n[4] exit"));
                if (response > 4 || response < 1) {
                    IO.println("Number must be between 1 and 4");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                IO.println("Not an option");
            }

        } 

        do { 
            switch (response) {
                case 1 -> {
                    
                }
            }
        } while (true);
        

    }

}