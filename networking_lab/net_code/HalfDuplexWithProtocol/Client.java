//package HalfDuplexWithProtocol;

/* import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", 8000);

        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter command (HELLO/TIME/BYE): ");
        String command = sc.nextLine();

        writer.println(command);

        String reply = reader.readLine();
        System.out.println("Server replied: " + reply);

        socket.close();
    }
} */

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {

        // Connect to Server
        Socket socket = new Socket("127.0.0.1", 8000);

        System.out.println("Connected to Server!");

        // For sending data to Server
        PrintWriter writer =
                new PrintWriter(socket.getOutputStream(), true);

        // For receiving data from Server
        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print(
                "Enter command (HELLO/TIME/DATE/DATETIME/BYE/QUIT): "
            );

            // Take command from user
            String command = sc.nextLine();

            // Send command to Server
            writer.println(command);

            // If QUIT, stop Client
            if (command.equalsIgnoreCase("QUIT")) {
                System.out.println("Closing connection...");
                break;
            }

            // Receive Server reply
            String reply = reader.readLine();

            System.out.println("Server replied: " + reply);
        }

        // Close connection
        socket.close();
        sc.close();

        System.out.println("Client closed.");
    }
}