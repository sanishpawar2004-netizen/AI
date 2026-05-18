import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Simple ChatBot");
        System.out.println("Type bye to stop");

        while (true) {

            System.out.print("You: ");
            String msg = sc.nextLine().toLowerCase();

            if (msg.equals("hello"))
                System.out.println("Bot: Hi!");

            else if (msg.equals("how are you"))
                System.out.println("Bot: I am fine.");

            else if (msg.equals("your name"))
                System.out.println("Bot: I am AI Bot.");

            else if (msg.equals("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            }

            else
                System.out.println("Bot: I don't understand.");
        }
    }
}