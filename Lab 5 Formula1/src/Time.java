public class Time implements Comparable<Time> {
    private int hours, min, sec, cent;

    public Time(int hours, int min, int sec, int cent) {
        this.hours = hours;
        this.min = min;
        this.sec = sec;
        this.cent = cent;
    }

    private int toCentiseconds() {
        return (((hours * 60 + min) * 60) + sec) * 100 + cent;
    }

    @Override
    public int compareTo(Time other) {
        return Integer.compare(this.toCentiseconds(), other.toCentiseconds());
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d.%02d", hours, min, sec, cent);
    }
}
