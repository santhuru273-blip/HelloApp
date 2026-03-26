public class HelloAppUC6 {
   

    public static void main(String[] args) {

        // If no names are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Build names with comma and space
        StringBuilder nameBuilder = new StringBuilder();

        for (String name : args) {
            nameBuilder.append(name).append(", ");
        }

        // Remove trailing ", "
        String names = nameBuilder.substring(0, nameBuilder.length() - 2);

        // Display greeting
        System.out.println("Hello, " + names + "!");
    }
}

