# chat-messenger

A simple client-server chat application built using Java Socket Programming (TCP). This project demonstrates real-time text communication between a client and a server through sockets while following a clean and modular project structure.

## Features

- Real-time client-server communication
- TCP socket-based messaging
- Continuous two-way chat
- Graceful chat termination using the `end` command
- Modular package structure
- Platform independent (Java Runtime Environment)

## Technologies Used

- Java
- Java Socket Programming
- TCP/IP Networking
- Java I/O Streams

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
├── README.md
├── LICENSE
└── .gitignore
```

## How It Works

1. Start the server.
2. Start the client.
3. The client connects to the server using TCP.
4. Both users can exchange text messages.
5. Typing `end` on either side terminates the chat gracefully.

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

- Chat logging with timestamps
- GUI using Java Swing
- File sharing
- User nicknames
- Message encryption

## Learning Outcomes

- Java Socket Programming
- TCP/IP Communication
- Client-Server Architecture
- Network Programming
- Java Input/Output Streams

## License

This project is licensed under the MIT License. See the **LICENSE** file for more details.

## Author

**Lokesh Sapkal**

GitHub: https://github.com/Lokesh-Sapkal
