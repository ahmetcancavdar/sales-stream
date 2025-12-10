import java.util.*;
import java.util.stream.Collectors;

public class Task3 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Eve", "Al", "Alice", "Bob", "ALEX", "alice", "Caroline", "Bo", "ALICE", "  alice  ", null
        );

        List<String> processed =
                names.stream()
                        .filter(Objects::nonNull)
                        .map(String::trim)
                        .filter(n -> n.length() > 3)
                        .map(String::toUpperCase)
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList());

        System.out.println("Orijinal:  " + names);
        System.out.println("İslenmis: " + processed);
    }
}
