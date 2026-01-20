import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientSemplice {

    public static void main(String[] args) {
        final String hostname = "127.0.0.1"; // localhost
        final int port = 12345;

        try (Socket socket = new Socket(hostname, port)) {

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);

            String serverMsg;

            while ((serverMsg = in.readLine()) != null) {
                System.out.println(serverMsg);

                String userInput = scanner.nextLine();
                out.println(userInput);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
