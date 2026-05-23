package work.homework;



public class Main {
    public static void main(String[] args) throws Exception {
        Game game = new Game(10.5, 20.3, 5, 100);
        game.setGamerName("Player1");
        game.setGameMode(null);  // будет выведено как "не указан"
        game.setSpecialField("abc123");  // будет выведено через геттер

        JsonMapper jsonMapper = new JsonMapper();
        String json = jsonMapper.writeObject(game);

        System.out.println("JSON результат:");
        System.out.println(json);
    }
}