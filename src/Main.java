import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] usernames = {"bob1", "søren69", "frank76"};
        String[] adgangskode = {"pass1", "pass2", "pass3"};
        int maxforsog = 3;
        boolean loggedin = false;

        loggedin = loginAttempt(usernames, adgangskode, maxforsog, input);

        if (!loggedin) {
            System.out.println("Konto låst efter 3 mislykkede forsøg. Prøv igen senere.");
        }

        input.close();
    }

    public static boolean checklogin(String[] usernames, String[] adgangskode, String brugernavn, String kodeord) {
        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equals(brugernavn)) {
                return adgangskode[i].equals(kodeord);
            }
        }
        return false;
    }

    public static boolean validateUser(String brugernavn, String[] usernames) {
        for (String navn : usernames) {
            if (navn.equals(brugernavn)) {
                return true;
            }
        }
        return false;
    }

    public static boolean loginAttempt(String[] usernames, String[] adgangskode, int maxforsog, Scanner input) {
        for (int forsog = 1; forsog <= maxforsog; forsog++) {
            System.out.print("Indtast brugernavn: ");
            String brugernavn = input.nextLine();

            System.out.print("Indtast kodeord: ");
            String kodeord = input.nextLine();

            if (checklogin(usernames, adgangskode, brugernavn, kodeord)) {
                System.out.println("Login successful");
                return true;
            } else {
                System.out.println("Login failed");
                System.out.println("Du har " + (maxforsog - forsog) + " forsøg tilbage");
            }
        }
        return false;
    }
}


