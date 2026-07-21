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

        String userName = "", filePath = "", fileName = "", clientMsg = "", serverMsg = "";

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH-mm_dd-MM-yyyy");
        String timeStamp = now.format(formatter);

        filePath = ".."+File.separator+"logs";
        File dir = new File(filePath);
        if(!(dir.exists()) || !(dir.isDirectory()))
        {
            dir.mkdirs();
        }
        
        fileName = ".."+File.separator+"logs"+File.separator+timeStamp+".txt";

        System.out.print("What is your name : ");
        userName = bobj2.readLine();

        DateTimeFormatter newFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        try
        {
            FileWriter fileWriter = new FileWriter(fileName);

            while((clientMsg = bobj1.readLine()) != null)
            {
                now = LocalDateTime.now();
                timeStamp = now.format(newFormatter);

                System.out.println("["+timeStamp+"] "+clientMsg);
                fileWriter.write("["+timeStamp+"] "+clientMsg+"\n\n");
                fileWriter.flush();
                
                System.out.print("Enter the message : ");
                serverMsg = bobj2.readLine();

                now = LocalDateTime.now();
                timeStamp = now.format(newFormatter);
                
                if(serverMsg.equalsIgnoreCase("end"))
                {
                    pobj.println("end");
                    break;
                }
                fileWriter.write("\t\t\t["+timeStamp+"] "+userName+" : "+serverMsg+"\n\n");
                fileWriter.flush();
                pobj.println("["+timeStamp+"] "+userName+" : "+serverMsg);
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

