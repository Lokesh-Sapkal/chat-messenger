package com.chat_messenger.client;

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

        String clientMsg = "", serverMsg = "";
        System.out.print("Enter the message for server : ");

        while(!(clientMsg = bobj2.readLine()).equalsIgnoreCase("end"))
        {
            pobj.println(clientMsg);

            serverMsg = bobj1.readLine();
            if((serverMsg == null) || (serverMsg.equalsIgnoreCase("end")))
            {
                break;
            }
            System.out.println("server says : "+serverMsg);
            System.out.print("Enter the message for server : ");
        }

        bobj2.close();
        bobj1.close();
        pobj.close();
        sobj.close();
    }
}