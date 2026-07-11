import java.net.*;
import java.io.*;

///////////////////////////////////////////////////////////////////////////////////////////
//
//	Class Name			:	ChatServer
//	Description			:	ChatServer is the server-side component of the Chat Messenger application.
//                          It listens for incoming client connections using Java TCP socket programming.
//
///////////////////////////////////////////////////////////////////////////////////////////
class ChatServer
{
    public static void main(String A[]) throws IOException
    {
        ServerSocket ssobj = new ServerSocket(3100);
        System.out.println("Server is waiting at port number 3100.");
        Socket sobj = ssobj.accept();
        System.out.println("Server is successfully connect with client.");
        
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        PrintStream pobj = new PrintStream(sobj.getOutputStream());
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        

        String str1 = bobj1.readLine();
        System.out.println("client says : "+str1);
        System.out.print("Enter the message for client : ");
        String str2 = bobj2.readLine();
        pobj.println(str2);

        bobj2.close();
        pobj.close();
        bobj1.close();
        sobj.close();
        ssobj.close();
    }
}