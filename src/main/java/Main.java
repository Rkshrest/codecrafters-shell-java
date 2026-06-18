import java.io.File;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Set<String> BUILTINS =
            Set.of("echo", "exit", "type");

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("$ ");

            String input = scanner.nextLine();

            if (input.isBlank()) {
                continue;
            }

            String[] parts = input.split(" ", 2);
            String command = parts[0];

            switch (command) {

                case "exit":
                    if (parts.length > 1 && parts[1].equals("0")) {
                        System.exit(0);
                    }
                    break;

                case "echo":
                    if (parts.length > 1) {
                        System.out.println(parts[1]);
                    } else {
                        System.out.println();
                    }
                    break;

                case "type":
                    if (parts.length > 1) {
                        handleType(parts[1]);
                    }
                    break;

                default:
                    System.out.println(command + ": command not found");
            }
        }
    }

    private static void handleType(String cmd) {

        if (BUILTINS.contains(cmd)) {
            System.out.println(cmd + " is a shell builtin");
            return;
        }

        String path = System.getenv("PATH");

        if (path != null) {
            String[] dirs = path.split(":");

            for (String dir : dirs) {

                File file = new File(dir, cmd);

                if (file.exists() && file.canExecute()) {
                    System.out.println(
                            cmd + " is " +
                            file.getAbsolutePath()
                    );
                    return;
                }
            }
        }

        System.out.println(cmd + ": not found");
    }
}