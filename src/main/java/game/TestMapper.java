package game;

public class TestMapper {
    public static void main(String[] args) throws NoSuchMethodException, IllegalAccessException, java.lang.reflect.InvocationTargetException {
        Game game = new Game("Gamer");

        JsonMapper mapper = new JsonMapper();

        System.out.println(mapper.writeObject(game));
    }
}