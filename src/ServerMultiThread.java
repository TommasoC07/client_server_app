import java.io.*;
import java.net.*;
public class ServerMultiThread {
    public static void main(String[] args) throws IOException {
        int port = 12345;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server avviato sulla porta " + port);
        while (true) {
// 1. Accetta la connessione
            Socket clientSocket = serverSocket.accept();
            System.out.println("Nuovo client connesso: " +
                    clientSocket.getInetAddress()
                    +":"+clientSocket.getPort());
// 2. Crea un thread per gestire questo client specifico
            ClientHandler clientHandler = new ClientHandler(clientSocket);
            new Thread(clientHandler).start();
        }
    }
}