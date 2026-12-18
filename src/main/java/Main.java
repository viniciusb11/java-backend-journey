public class Main {
    public static void main(String[] args) {
        Registry registry = new Registry();
        Player player = new Player();
        Player player2 = new Player();
        Player player3 = new Player();
        Player player4 = new Player();
        player.setName("Junior");
        player2.setName("Herbert");
        player3.setName("Dallas");
        player4.setName("Junior");

        System.out.println(registry.register(player));
        System.out.println(registry.register(player2));
        System.out.println(registry.register(player3));
        System.out.println(registry.register(player4));
        System.out.println(registry.count());
        System.out.println(registry.find("Herbert"));
        System.out.println(registry.find("Ghost"));
        System.out.println(registry.remove("Dallas"));
        System.out.println(registry.count());
    }
}
