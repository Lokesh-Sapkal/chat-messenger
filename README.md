# chat-messenger

A client-server chat application built using Java Socket Programming (TCP) that enables real-time text communication between two users. The application supports user nicknames and automatically stores chat conversations in timestamp-based log files for future reference.

## Features

- Real-time client-server communication
- TCP socket-based messaging
- Continuous two-way chat
- User nickname support
- Automatic chat logging
- Timestamp-based log file generation
- Graceful chat termination using the `end` command
- Modular package structure
- Platform independent (Java Runtime Environment)

## Technologies Used

- Java
- Java Socket Programming
- TCP/IP Networking
- Java I/O
- java.time API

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
├── README.md
├── LICENSE
└── .gitignore
```

## How It Works

1. Start the server.
2. Start the client.
3. The client connects to the server using TCP.
4. Enter user nick names.
5. Both users can exchange text messages.
6. Typing `end` on either side terminates the chat gracefully.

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
- TCP/IP Communication
- Client-Server Architecture
- Network Programming
- Java Input/Output Streams
- File handling
- Timestamp-based file name

## License

This project is licensed under the MIT License. See the **LICENSE** file for more details.

## Author

**Lokesh Sapkal**

GitHub: https://github.com/Lokesh-Sapkal
