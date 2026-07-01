import java.util.ArrayList;
import java.util.Scanner;

class Account {

    String website;
    String username;
    String password;

    Account(String website, String username, String password) {
        this.website = website;
        this.username = username;
        this.password = password;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Website : " + website);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }
}

public class PasswordManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        while (true) {

            System.out.println("\n===== PASSWORD MANAGER =====");
            System.out.println("1. Add Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Update Password");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Website: ");
                    String website = sc.nextLine();

                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    accounts.add(new Account(website, username, password));

                    System.out.println("Account Added Successfully!");
                    break;

                case 2:

                    // TODO: View all accounts
                    break;

                case 3:

                    // TODO: Search account by website
                    break;

                case 4:

                    // TODO: Update password
                    break;

                case 5:

                    // TODO: Delete account
                    break;

                case 6:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}