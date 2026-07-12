package com.chat_messenger.server;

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

        String clientMsg = "", serverMsg = "";

        while((clientMsg = bobj1.readLine()) != null)
        {
            System.out.println("client says : "+clientMsg);
            
            System.out.print("Enter the message for client : ");
            serverMsg = bobj2.readLine();
            if(serverMsg.equalsIgnoreCase("end"))
            {
                pobj.println(serverMsg);
                break;
            }
            pobj.println(serverMsg);
        }

        bobj2.close();
        pobj.close();
        bobj1.close();
        sobj.close();
        ssobj.close();
    }
}

