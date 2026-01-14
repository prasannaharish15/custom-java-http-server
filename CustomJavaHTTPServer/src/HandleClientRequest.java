import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;


public class HandleClientRequest extends Thread{
    private Socket thisSocket;
    private HelperClass helperClass;


    public HandleClientRequest(Socket socket) {
        this.thisSocket=socket;
        this.helperClass=new HelperClass();
    }

    @Override
    public void run() {
        try{
            handleRequest(thisSocket);
        }
        catch (Exception e){
            System.out.println("PrintStackTrace:");
            e.printStackTrace();
            System.out.println("Error Message:"+e.getMessage());
        }


    }

    private void handleRequest(Socket thisSocket) throws Exception {
        InputStream inputStream=thisSocket.getInputStream();
        OutputStream outputStream=thisSocket.getOutputStream();

        StringBuilder hearder=new StringBuilder();
        int ch;
        while ((ch = inputStream.read()) != -1) {
           hearder.append((char)ch);
           if(hearder.toString().endsWith("\r\n\r\n")){
               break;
           }
        }

        String headerRequest = hearder.toString();
        System.out.println("HEADERS:\n" + headerRequest);
        if (headerRequest.isEmpty()) return;

        String[] headerLines=headerRequest.split("\r\n");
        String[] headerFirstLine=headerLines[0].split(" ");
        String method=headerFirstLine[0];
        String path=headerFirstLine[1];

        int contentLength=0;
        String boundary=null;

        Map<String,String>requestHeaderMap=new HashMap<>();
        for(int i=1;i<headerLines.length;i++){
            String line=headerLines[i];
            requestHeaderMap.put(line.split(":")[0],line);
            if(line.startsWith("Content-Length")){
                contentLength=Integer.parseInt(line.split(":")[1].trim());
            }
            if(line.startsWith("Content-Type")&&line.contains("boundary=")){
                boundary=line.split("boundary=")[1];
            }
        }


        if(method.equals("POST")&&path.equals("/upload")){
            byte[] body = inputStream.readNBytes(contentLength);

            byte[] imageByte=helperClass.exractImage(body,boundary);
            String fileName=helperClass.exractFileName(body);
            helperClass.saveImage(imageByte,fileName,outputStream);


        }
        else if(method.equals("GET")&&path.equals("/image")){
            helperClass.sendImages(outputStream);
        }
        else if(method.equals("GET")&&path.equals("/alive")){
            ResponseClass.sendResponse(outputStream,"true");

        }
        else {
            ResponseClass.send404(outputStream);
        }

        thisSocket.close();

    }
}
