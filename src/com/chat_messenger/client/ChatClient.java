import java.net.*;
import java.io.*;

///////////////////////////////////////////////////////////////////////////////////////////
//
//	Class Name			:	ChatClient
//	Description			:	ChatClient is the client-side component of the Chat Messenger application.
//                          It establishes a TCP socket connection with the server to enable real-time text communication.
//
///////////////////////////////////////////////////////////////////////////////////////////
class ChatClient
{
    public static void main(String A[]) throws IOException
    {


        Socket sobj = new Socket("localhost",3100);


        PrintStream pobj = new PrintStream(sobj.getOutputStream());
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter the message for server : ");
        String str1 = bobj2.readLine();
        pobj.println(str1);



        String str2 = bobj1.readLine();
        System.out.println("server says : "+str2);

        bobj2.close();
        bobj1.close();
        pobj.close();
        sobj.close();
    }
}