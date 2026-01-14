//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CustomHttpServer customHttpServer=new CustomHttpServer();
        try{
            customHttpServer.startServer();
        }
        catch (Exception e){
            System.out.println("PrintStackTrace:");
            e.printStackTrace();
            System.out.println("Error Message:"+e.getMessage());

        }



    }
}