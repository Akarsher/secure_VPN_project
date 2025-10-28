package server;

import java.io.*;
import java.net.*;

public class ServerMain {
    private static final int PORT = 9999; // later load from properties

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERVER] Listening on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("[SERVER] Client connected: " + clientSocket.getInetAddress());

                // Handle client in a new thread
                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            writer.println("Welcome to the VPN Server!");
            
            String clientMessage;
            while ((clientMessage = reader.readLine()) != null) {
                System.out.println("[SERVER] Received: " + clientMessage);

                if ("exit".equalsIgnoreCase(clientMessage)) {
                    writer.println("Goodbye!");
                    break;
                }
                writer.println("Echo from Server: " + clientMessage);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
