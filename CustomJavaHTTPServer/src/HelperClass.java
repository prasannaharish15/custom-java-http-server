import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;
import java.util.Base64;

public class HelperClass {
    static final String url="jdbc:mysql://localhost:3306/custom_javahttp_server";
    static final String userName="root";
    static final String password="@prasanna123";



    public byte[] exractImage(byte[] body, String boundary) {
        String bodyStr=new String(body);

        String startMarker="\r\n\r\n";
        int startIndex=bodyStr.indexOf(startMarker);
        if(startIndex ==-1){
            return null;
        }
        startIndex+=startMarker.length();
        String endBoundary="\r\n--"+boundary;
        int endIndex=bodyStr.indexOf(endBoundary,startIndex);
        if(endIndex==-1){
            return null;
        }
        System.out.println("imageByteStart:"+startIndex);
        System.out.println("imageByteEnd:"+endIndex);
        byte[] imageByte= Arrays.copyOfRange(body,startIndex,endIndex);
        return imageByte;
    }



    public String exractFileName(byte[] body) {
        String bodyStr=new String(body);
        int startIndex=bodyStr.indexOf("filename=\"");
        startIndex+="filename=\"".length();
        int endIndex=bodyStr.indexOf("\"",startIndex);
        return bodyStr.substring(startIndex,endIndex);
    }

    public void saveImage(byte[] imageByte, String fileName, OutputStream outputStream) throws Exception{
        Connection connection= DriverManager.getConnection(url,userName,password);
        PreparedStatement ps=connection.prepareStatement("INSERT INTO image_db (IMAGENAME,IMAGEDATA) VALUES (?,?)");
        ps.setString(1,fileName);
        ps.setBytes(2,imageByte);
        ps.executeUpdate();
        connection.close();
        ps.close();
        ResponseClass.sendResponse(outputStream,"Image uploaded successfully");
    }

    public void sendImages(OutputStream outputStream) throws Exception {
        Connection connection=DriverManager.getConnection(url,userName,password);
        PreparedStatement ps=connection.prepareStatement("select * from image_db");
        ResultSet table= ps.executeQuery();
        StringBuilder jsonResult=new StringBuilder("[");
        boolean first=true;
        while(table.next()){
            int id=table.getInt("id");
            String imageName=table.getString("imagename");
            byte[] imageData= table.getBytes("imagedata");
            String base64= Base64.getEncoder().encodeToString(imageData);
            if(!first){
                jsonResult.append(",");
            }
            first=false;
            jsonResult.append("{")
                    .append("\"id\":").append(id).append(",")
                    .append("\"imageName\":\"").append(imageName).append("\",")
                    .append("\"imageData\":\"").append(base64).append("\"")
                    .append("}");
        }
        jsonResult.append("]");
        connection.close();
        ps.close();
        table.close();
        ResponseClass.sendJSON(outputStream,jsonResult.toString());

    }


}
