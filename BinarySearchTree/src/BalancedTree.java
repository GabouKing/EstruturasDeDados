import java.util.Map;
import java.util.TreeMap;

public class BalancedTree {

    public static void main(String[] args) {

        Map<Integer, String> users = new TreeMap<>();

        users.put(50, "Gabriel");
        users.put(20, "Ana");
        users.put(80, "Carlos");
        users.put(10, "Maria");
        users.put(30, "João");
        users.put(70, "Pedro");
        users.put(90, "Lucas");

        System.out.println("Usuário 70:");
        System.out.println(users.get(70));

        System.out.println("\nUsuários ordenados:");

        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            System.out.println(
                    entry.getKey() + " - " + entry.getValue()
            );
        }
    }
}