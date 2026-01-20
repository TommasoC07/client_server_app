import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * questo thread viene lanciato dal server a fronte di una richiesta di
 * connessione da parte di un client
 */
class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {

            String username;
            do {
                out.println("Inserisci username:");
                username = in.readLine();
            } while (!username.equals("username"));

            String password;
            do {
                out.println("Inserisci password:");
                password = in.readLine();
            } while (!password.equals("password"));

            out.println("Benvenuto! Quanti punti vuoi inserire?");
            int n = Integer.parseInt(in.readLine());

            if (n < 2) {
                out.println("Errore: devi inserire almeno 2 punti");
                return;
            }
            double x1;
            do {
                out.println("Inserisci l'ascissa del primo punto:");
                x1 = Double.parseDouble(in.readLine());
                if(x1<0)
                    out.println("Inserisci un numero valido");
            }while(x1<0);

            double y1;
            do {
                out.println("Inserisci l'ordinata del primo punto:");
                y1 = Double.parseDouble(in.readLine());
                if(y1<0)
                    out.println("Inserisci un numero valido");
            }while(y1<0);

            double xStart = x1;
            double yStart = y1;

            double perimetro = 0.0;

            for (int i = 1; i < n; i++) {
                double x;
                do {
                    out.println("Inserisci l'ascissa del punto successivo " + (i + 1) + ":");
                    x = Double.parseDouble(in.readLine());
                    if(x<0)
                        out.println("Inserisci un numero valido");
                }while(x<0);

                double y;
                do {
                    out.println("Inserisci l'ordinata del punto successivo " + (i + 1) + ":");
                    y = Double.parseDouble(in.readLine());
                    if(y<0)
                        out.println("Inserisci un numero valido");
                }while(y<0);

                perimetro += Math.sqrt(Math.pow(x - x1, 2) + Math.pow(y - y1, 2));

                x1 = x;
                y1 = y;
            }

            perimetro += Math.sqrt(
                    Math.pow(xStart - x1, 2) + Math.pow(yStart - y1, 2));

            out.println("Il perimetro del poligono è: " + perimetro);

        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println(e.toString());
            }
        }
    }
}
