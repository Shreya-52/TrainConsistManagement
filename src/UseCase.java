import java.util.LinkedList;
import java.util.List;

public class UseCase {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("UC4 - Maintain Ordered Bogie Consist");
        System.out.println("======================================\n");

        // Create LinkedList (maintains order + efficient insert/remove)
        List<String> trainConsist = new LinkedList<>();

        // ---- Initial Bogies ----
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Train Consist:");
        System.out.println(trainConsist);

        // ---- Insert Pantry Car at position 2 ----
        trainConsist.add(2, "