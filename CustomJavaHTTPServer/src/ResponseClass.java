import java.io.OutputStream;

public class ResponseClass {
    public static void sendResponse(OutputStream outputStream, String msg) throws Exception{

        String response="HTTP/1.1 200 OK\r\n"+
                cors()+
                "Content-Type: text/plain\r\n\r\n"+
                msg;
        outputStream.write(response.getBytes());
        outputStream.flush();
    }
    public static void sendJSON(OutputStream outputStream, String json) throws Exception{
        String response="HTTP/1.1 200 OK\r\n"+
                cors()+
                "Content-Type: application/json\r\n\r\n"+
                json;

        outputStream.write(response.getBytes());
        outputStream.flush();

    }
    public static void send404(OutputStream outputStream) throws Exception {
        String response =
                "HTTP/1.1 404 Not Found\r\n" +
                        cors() +
                        "Content-Type: text/plain\r\n\r\nNot Found";

        outputStream.write(response.getBytes());
        outputStream.flush();
    }

    private static String cors() {
        return "Access-Control-Allow-Origin: *\r\n" +
                "Access-Control-Allow-Methods: GET, POST\r\n" +
                "Access-Control-Allow-Headers: Content-Type\r\n";
    }
}
