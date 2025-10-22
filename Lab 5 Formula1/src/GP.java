import java.util.*;

public class GP {

    private String name;
    private Map<Driver, Time> results = new HashMap<>();

    public GP(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    protected void addTime(Driver d, Time t) {
        results.put(d, t);
    }

    /**
     * @return list of Driver Objects sorted in ascending way according to the race time
     */
    public List<Driver> getGPRanking() {
        List<Driver> ranking = new ArrayList<>(results.keySet());
        ranking.sort(Comparator.comparing(results::get));
        return ranking;
    }

    /**
     * @param Driver Object
     * @return ranking (starting from 1)
     */
    public int getPosition(Driver driver) {
        List<Driver> ranking = getGPRanking();
        return ranking.indexOf(driver) + 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + " GP Results:\n");
        int pos = 1;
        for (Driver d : getGPRanking()) {
            sb.append(pos++).append(". ").append(d.getName())
              .append(" - ").append(results.get(d)).append("\n");
        }
        return sb.toString();
    }
}
