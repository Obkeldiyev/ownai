import java.util.*;

public class Driver {

    private String name;
    private Map<GP, Time> races = new HashMap<>();

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * @return List of raced GPs
     */
    public Collection<GP> getRaced() {
        return races.keySet();
    }

    protected void addRace(GP gp, Time t) {
        races.put(gp, t);
    }

    /**
     * Compute total points
     */
    public int getPoints() {
        int points = 0;
        for (GP gp : races.keySet()) {
            int pos = gp.getPosition(this);
            switch (pos) {
                case 1:
                    points += 25;
                    break;
                case 2:
                    points += 18;
                    break;
                case 3:
                    points += 15;
                    break;
                case 4:
                    points += 12;
                    break;
                case 5:
                    points += 10;
                    break;
                case 6:
                    points += 8;
                    break;
                case 7:
                    points += 6;
                    break;
                case 8:
                    points += 4;
                    break;
                case 9:
                    points += 2;
                    break;
                case 10:
                    points += 1;
                    break;
                default:
                    points += 0;
                    break;
            }
        }
        return points;
    }

    @Override
    public String toString() {
        return name + " (" + getPoints() + " pts)";
    }
}
