import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] usernames = {"bob1", "søren69", "frank76"};
        String[] adgangskode = {"pass1", "pass2", "pass3"};
        int maxforsøg = 3;
        boolean loggedin = false;

        for (int forsøg = 0; forsøg < maxforsøg; forsøg++) {
            System.out.println("intast brugernavn: ");
            String brugernavn = input.nextLine();

            System.out.println("intast kodeord: ");
            String kodeord = input.nextLine();

            if (checklogin(usernames, adgangskode, brugernavn, kodeord)) {
                System.out.println("Login successful");
                loggedin = true;
                break;
            }
            else  {
                System.out.println("Login failed");
                System.out.println("du har " + (maxforsøg - forsøg ) + "forsøg tilbage");
            }
        }

        if (!loggedin){
            System.out.println("konto låst efter 3 mislykkedt forsøg prøv igen senere");
        }

        input.close();
    }


    public static boolean checklogin(String[]usernames, String[] adgangskode, String brugernavn, String kodeord) {
            for(int i = 0; i < usernames.length; i++){
                if (usernames[i].equals(brugernavn)){
                    return adgangskode[i].equals(kodeord);
                }
            }

        return false;
    }

    public static boolean validateUser(String brugernavn, String[] usernames ) {
      for (String burgernavn : usernames) {
          if (burgernavn.equals(brugernavn)){
              return true;
          }
      }
        return false;
    }

    public static void loginAttempt() {

    }
}

