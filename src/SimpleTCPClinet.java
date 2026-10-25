import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SimpleTCPClinet {

    public static void main(String[] args){


        String HOST = "51.91.125.86";
        int PORT = 5251;
        String Password = "TCP I like!";

        try (Socket socket = new Socket(HOST,PORT)) {
            //Pobieranie wiadomosci od serwera

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

            //wysyłanie wiadomosci

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true , StandardCharsets.UTF_8);

            //odebranie wiadomosci od serwera

            String messageFromServer = in.readLine();
            System.out.println("Server:" + messageFromServer);
            out.println(Password);
            String messageFromClient = in.readLine();
            System.out.println("Server_Sec:" + messageFromClient);

        } catch (IOException ex){

            System.err.println("Error:" + ex.getMessage());
        }



    }
}
