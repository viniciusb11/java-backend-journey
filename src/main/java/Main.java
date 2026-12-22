public class Main {
    public static void main(String[] args) {
        Registry registry = new Registry();
        Player player = new Player("Junior", 1, 20);
        Player player2 = new Player("Albert", 2, 20);
        Player player3 = new Player("Daiane", 5, 5);
        Player player4 = new Player("Pierre", 2, 90);

        registry.register(player);
        registry.register(player2);
        registry.register(player3);
        registry.register(player4);


        for (Player p : registry.rankByScore()) {
            System.out.println(p.toString());
        }


//        System.out.println(registry.register(player));
//        System.out.println(registry.register(player2));
//        System.out.println(registry.register(player3));
//        System.out.println(registry.register(player4));
//        System.out.println(registry.count());
//        System.out.println(registry.find("Herbert"));
//        System.out.println(registry.find("Ghost"));
//        System.out.println(registry.remove("Dallas"));
//        System.out.println(registry.count());
    }
}
