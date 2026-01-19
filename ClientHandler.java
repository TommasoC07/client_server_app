
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
/**
* questo thread viene lanciato dal server a fronte di una richiesta di
connessione
* da parte di un client
*/
class ClientHandler implements Runnable {
//socket per il flusso dei dati
private Socket socket;
private int a;
public ClientHandler(Socket socket) {
this.socket = socket;
}
@Override
public void run() {
try (
BufferedReader in = new BufferedReader(new
InputStreamReader(socket.getInputStream()));
PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
) {
do{
a=0;
out.println("Benvenuto! Inserisci l'username:");
String username = in.readLine();
if(username.equals("username")){
a=1;
}
}while(a==0);
do{
a=0;
out.println("Inserisci password: ");
String password = in.readLine();
if(password.equals("password")){
a=1;
};
}while(a==0);
String password = in.readLine();
out.println("Benvenuto! Quanti punti vuoi inserire?");
int n = Integer.parseInt(in.readLine());
if(n<2){
out.println("Errore: devi inserire almeno 2 punti");
return;
}
out.println("Inserisci i punti nel formato x,y");
out.println("Inserisci l'ascissa del primo punto:");
float x1 = Float.parseFloat(in.readLine());
out.println("Inserisci l'ordinata del primo punto:");
float y1 = Float.parseFloat(in.readLine());
int xPrec = 0, yPrec = 0, perimetro = 0;
for (int i = 1; i < n; i++){
out.println("Inserisci l'ascissa del punto "+(i+1)+":");
xPrec = Integer.parseInt(in.readLine());
out.println("Inserisci l'ordinata del punto "+(i+1)+":");
yPrec = Integer.parseInt(in.readLine());
perimetro += Math.sqrt(Math.pow(xPrec-x1, 2) + Math.pow(yPrec-
y1, 2));
x1 = xPrec;
y1 = yPrec;
}
perimetro += Math.sqrt(Math.pow(xPrec-x1, 2) + Math.pow(yPrec-
y1, 2));
out.println("Il perimetro del poligono è: " + perimetro);
} catch (IOException e) {
e.printStackTrace();
} finally {
try { socket.close(); } catch (IOException e)
{ System.out.println(e.toString()); }
}
}
}
