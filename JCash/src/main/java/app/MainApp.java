package app;

import model.User;
import service.*;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService =
                new UserService();

        AuthService authService =
                new AuthService();

        BankingService bank =
                new BankingService();

        while (true) {

            System.out.println("\n=== JCASH BANK ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Full Name: ");
                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Mobile Number: ");
                    String mobile =
                            sc.nextLine();

                    System.out.print(
                            "PIN: ");
                    String pin =
                            sc.nextLine();

                    userService.registerUser(
                            mobile,
                            pin,
                            name);

                    break;

                case 2:

                    User user = null;

                    int attempts = 0;

                    while (attempts < 3) {

                        System.out.print(
                                "Mobile Number: ");
                        String m =
                                sc.nextLine();

                        System.out.print(
                                "PIN: ");
                        String p =
                                sc.nextLine();

                        user =
                                authService.login(
                                        m, p);

                        if (user != null)
                            break;

                        attempts++;

                        System.out.println(
                                "Invalid Login");
                    }

                    if (user == null) {
                        System.out.println(
                                "Account Locked");
                        break;
                    }

                    int menu;

                    do {

                        System.out.println(
                                "\n1. Balance");
                        System.out.println(
                                "2. Cash In");
                        System.out.println(
                                "3. Transfer");
                        System.out.println(
                                "4. Logs");
                        System.out.println(
                                "5. Logout");

                        menu =
                                sc.nextInt();

                        switch (menu) {

                            case 1:
                                bank.checkBalance(user);
                                break;

                            case 2:

                                System.out.print(
                                        "Amount: ");

                                double cash =
                                        sc.nextDouble();

                                bank.cashIn(
                                        user,
                                        cash);

                                break;

                            case 3:

                                sc.nextLine();

                                System.out.print(
                                        "Receiver Mobile: ");

                                String receiver =
                                        sc.nextLine();

                                System.out.print(
                                        "Amount: ");

                                double amount =
                                        sc.nextDouble();

                                bank.transfer(
                                        user,
                                        receiver,
                                        amount);

                                break;

                            case 4:

                                bank.viewTransactions(
                                        user.getId());

                                break;
                        }

                    } while (menu != 5);

                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}