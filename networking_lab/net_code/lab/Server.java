package lab;
import java.io.*;
import java.net.*;
import java.time.*;

public class Server {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(6000);

        System.out.println("Server waiting...");

        Socket client = server.accept();

        System.out.println("Client connected!");
        BufferedReader input = new BufferedReader(
            new InputStreamReader(client.getInputStream())
        );
        
        PrintWriter output = new PrintWriter(
            client.getOutputStream(), true
        );

        String msg;

        while ((msg = input.readLine()) != null) {

            String response;

            if (msg.equalsIgnoreCase("Hi")) {
                response = "Hello";
            }

            else if (msg.equalsIgnoreCase("Date")) {
                response = LocalDate.now().toString();
            }

            else if (msg.equalsIgnoreCase("Time")) {
                response = LocalTime.now().toString();
            }

            else if (msg.equalsIgnoreCase("IP")) {
                response = InetAddress.getLocalHost()
                                      .getHostAddress();
            }

            else if (msg.equalsIgnoreCase("Exit")) {
                break;
            }

            else {
                response = "Invalid Request";
            }

            output.println(response);
        }

        input.close();
        output.close();
        client.close();
        server.close();

        System.out.println("Server closed.");
    }
}

