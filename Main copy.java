import java.util.Scanner;

public class Main{
    static public void main(String[]args){
    //addressing all variables needed
        String email;
        String username;
        String domain;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your email: ");
        email = scanner.nextLine();
     //checking for spaces
    if (email.contains(" ")) {

        System.out.println("invalid email");
        System.exit(0);

    }
    //checking for @
    else if (email.contains("@")) {

        username = email.substring(0, email.indexOf("@"));

        domain = email.substring(email.indexOf("@") + 1);

        System.out.println("Email: " + email);

        System.out.println("Username: " + username);

        System.out.println("Domain: " + domain);
    }
    //shut down if no @ is found
    else {
            System.out.println("invalid email");
            System.exit(0);
    }
        scanner.close();
    }
}
//created by jamismental
