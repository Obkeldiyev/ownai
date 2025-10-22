import java.util.*;

public class Championship {

    private Map<String, Driver> drivers = new HashMap<>();
    private Map<String, GP> gps = new HashMap<>();

    /**
     * Creates a new driver and puts it in the championship
     */
    public Driver createDriver(String name) {
        if (drivers.containsKey(name)) return drivers.get(name);
        Driver d = new Driver(name);
        drivers.put(name, d);
        return d;
    }

    /**
     * @return the list of Drivers
     */
    public Collection<Driver> getDrivers() {
        return drivers.values();
    }

    /**
     * @param driver's name
     * @return the corresponding Driver object
     */
    public Driver getDriver(String name) {
        return drivers.get(name);
    }

    /**
     * @param GP name
     * @return the corresponding GP object
     */
    public GP defineGrandPrix(String name) {
        if (gps.containsKey(name)) return gps.get(name);
        GP gp = new GP(name);
        gps.put(name, gp);
        return gp;
    }

    /**
     * @param GP name
     * @return the corresponding GP object
     */
    public GP getGrandPrix(String name) {
        return gps.get(name);
    }

    /**
     * @param gp
     * @param r
     * @param hours
     * @param min
     * @param sec
     * @param cent
     * @return Time object
     */
    public Time setTime(GP gp, Driver r, int hours, int min, int sec, int cent) {
        Time t = new Time(hours, min, sec, cent);
        gp.addTime(r, t);
        r.addRace(gp, t);
        return t;
    }

    /**
     * @return drivers ranking sorted according to their points
     */
    public List<Driver> getChampionshipRanking() {
        List<Driver> ranking = new ArrayList<>(drivers.values());
        ranking.sort((a, b) -> Integer.compare(b.getPoints(), a.getPoints()));
        return ranking;
    }
}
