package com.chat_messenger.server;

import java.net.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

        String userName = "", fileName = "", clientMsg = "", serverMsg = "";

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH-mm_dd-MM-yyyy");
        String timeStamp = now.format(formatter);
        fileName = ".."+File.separator+"logs"+File.separator+timeStamp+".txt";

        System.out.print("What is your name : ");
        userName = bobj2.readLine();

        try
        {
            FileWriter fileWriter = new FileWriter(fileName);

            while((clientMsg = bobj1.readLine()) != null)
            {
                System.out.println(clientMsg);
                fileWriter.write(clientMsg+"\n\n");
                
                System.out.print("Enter the message : ");
                serverMsg = bobj2.readLine();
                if(serverMsg.equalsIgnoreCase("end"))
                {
                    pobj.println("end");
                    break;
                }
                fileWriter.write("\t\t\t"+userName+" : "+serverMsg+"\n\n");
                pobj.println(userName+" : "+serverMsg);
            }

            fileWriter.close();
        }
        catch(IOException eobj1)
        {
            System.out.println("IOException occurred.");
            eobj1.printStackTrace();
        }
        catch(Exception eobj2)
        {
            System.out.println("Generic Exception occurred.");
            eobj2.printStackTrace();
        }
        finally
        {
            bobj2.close();
            pobj.close();
            bobj1.close();
            sobj.close();
            ssobj.close();
        }
    }
}

