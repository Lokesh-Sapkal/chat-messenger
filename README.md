# chat-messenger

A client-server chat application built using Java Socket Programming (TCP) that enables real-time text communication between two users. The application supports user nicknames, automatically creates log directories and stores chat conversations in timestamp-based log files with timestamps recorded for every exchanged message for future reference.

## Features

- Real-time client-server communication
- TCP socket-based communication
- Continuous two-way messaging
- User nickname support
- Automatic creation of the log directory
- Automatic chat logging
- Timestamp-based log file generation
- Timestamp for every exchanged message
- Graceful chat termination using the `end` command
- Modular package structure
- Platform independent (Java Runtime Environment)

## Technologies Used

- Java
- Java Socket Programming
- TCP/IP Networking
- Java I/O Streams
- File Handling
- Java Time API (java.time)

## Project Structure

```
chat-messenger/
│
├── src/
│   └── com/
│       └── chat_messenger/
│           ├── client/
│           │   └── ChatClient.java
│           └── server/
│               └── ChatServer.java
│
├── logs
│   └── HH-mm_dd-MM-yyyy.txt
│
├── README.md
├── LICENSE
└── .gitignore
```

## How It Works

1. Start the server application.
2. Start the client application.
3. The client connects to the server using TCP.
4. Enter a nickname on both sides.
5. Every conversation is automatically stored in a timestamp-based log file.
6. Each chat message is recorded with its own timestamp.
7. Typing `end` on either side terminates the chat gracefully.

## How to Run

### Compile

```bash
javac -d . src/com/chat_messenger/server/ChatServer.java
javac -d . src/com/chat_messenger/client/ChatClient.java
```

### Run Server

```bash
java com.chat_messenger.server.ChatServer
```

### Run Client

```bash
java com.chat_messenger.client.ChatClient
```

## Future Enhancements

- GUI using Java Swing
- File sharing
- Message encryption

## Learning Outcomes

- Java Socket Programming
- TCP/IP Networking
- Client-Server Architecture
- Network-based Application Development
- Java Input/Output Streams
- File handling
- Date and Time API (java.time)

## License

This project is licensed under the MIT License. See the **LICENSE** file for more details.

## Author

**Lokesh Sapkal**

GitHub: https://github.com/Lokesh-Sapkal
