//package HalfDuplexWithProtocol;


import java.io.*;
import java.net.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(8000);
        System.out.println("Protocol Server waiting...");

        Socket client = server.accept();
        System.out.println("Client connected!");

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(client.getInputStream())
                );

        PrintWriter writer =
                new PrintWriter(client.getOutputStream(), true);

        while (true) {

            // Receive command from Client
            String command = reader.readLine();

            // If Client disconnects
            if (command == null) {
                break;
            }

            System.out.println("Client sent command: " + command);

            // QUIT command
            if (command.equalsIgnoreCase("QUIT")) {
                System.out.println("Client requested to quit.");
                break;
            }

            String reply;

            // HELLO command
            if (command.equalsIgnoreCase("HELLO")) {

                reply = "Hi Client, Server is ready!";

            // TIME command
            } else if (command.equalsIgnoreCase("TIME")) {

                SimpleDateFormat timeFormat =
                        new SimpleDateFormat("HH:mm:ss");

                reply = "Current time: " + timeFormat.format(new Date());

            // DATE command
            } else if (command.equalsIgnoreCase("DATE")) {

                SimpleDateFormat dateFormat =
                        new SimpleDateFormat("dd-MM-yyyy");

                reply = "Current date: " + dateFormat.format(new Date());

            // DATETIME command
            } else if (command.equalsIgnoreCase("DATETIME")) {

                reply = "Current date and time: " + new Date();

            // BYE command
            } else if (command.equalsIgnoreCase("BYE")) {

                reply = "Goodbye!";

            // Invalid command
            } else {

                reply = "Invalid command";

            }

            // Send reply to Client
            writer.println(reply);

            System.out.println("Reply sent: " + reply);
        }

        // Close connections
        client.close();
        server.close();

        System.out.println("Server closed.");
    }
}
