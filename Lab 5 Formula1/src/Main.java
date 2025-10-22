public class Main {
    public static void main(String[] args) {
        Championship champ = new Championship();

        Driver hamilton = champ.createDriver("Hamilton");
        Driver verstappen = champ.createDriver("Verstappen");
        Driver leclerc = champ.createDriver("Leclerc");

        GP monza = champ.defineGrandPrix("Monza");
        GP spa = champ.defineGrandPrix("Spa");

        champ.setTime(monza, hamilton, 1, 20, 15, 30);
        champ.setTime(monza, verstappen, 1, 19, 50, 10);
        champ.setTime(monza, leclerc, 1, 21, 10, 50);

        champ.setTime(spa, hamilton, 1, 18, 40, 90);
        champ.setTime(spa, verstappen, 1, 17, 59, 80);
        champ.setTime(spa, leclerc, 1, 20, 15, 25);

        System.out.println(monza);
        System.out.println(spa);

        System.out.println("\n🏁 Championship Ranking:");
        int rank = 1;
        for (Driver d : champ.getChampionshipRanking()) {
            System.out.println(rank++ + ". " + d);
        }
    }
}
