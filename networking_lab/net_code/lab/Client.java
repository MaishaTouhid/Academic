package lab;


import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("127.0.0.1", 6000);

        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in)
        );

        PrintWriter output = new PrintWriter(
            socket.getOutputStream(), true
        );

        BufferedReader input = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        String msg;

        while (true) {

            System.out.print("Enter message: ");

            msg = keyboard.readLine();

            output.println(msg);

            if (msg.equalsIgnoreCase("Exit")) {
                break;
            }

            String response = input.readLine();

            System.out.println("Server Response: " + response);
        }

        keyboard.close();
        input.close();
        output.close();
        socket.close();

        System.out.println("Client disconnected.");
    }
}
