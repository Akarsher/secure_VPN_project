package client;

import java.io.*;
import java.net.*;

public class ClientMain {
    private static final String SERVER_IP = "127.0.0.1"; // later from properties
    private static final int SERVER_PORT = 9999;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_IP, SERVER_PORT);
             BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("[CLIENT] Connected to server at " + SERVER_IP + ":" + SERVER_PORT);

            // Read welcome message
            System.out.println(reader.readLine());

            // Chat loop
            String userInput;
            while (true) {
                System.out.print("Enter message: ");
                userInput = consoleInput.readLine();
                writer.println(userInput);

                String response = reader.readLine();
                System.out.println("[SERVER RESPONSE] " + response);

                if ("exit".equalsIgnoreCase(userInput)) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
