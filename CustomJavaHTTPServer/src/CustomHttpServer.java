import java.net.ServerSocket;
import java.net.Socket;


public class CustomHttpServer  {
    static final int port=10000;
    public void startServer() throws Exception {
        ServerSocket serverSocket=new ServerSocket(port);
        System.out.println("Server Running on Port:"+port);

        while(true){
            Socket socket=serverSocket.accept();
            HandleClientRequest handleClientRequest=new HandleClientRequest(socket);
            handleClientRequest.start();



        }


    }
}
