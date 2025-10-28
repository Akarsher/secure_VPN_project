# Secure VPN Project

A Java-based client-server VPN application with encryption and authentication capabilities.

## Overview

This project implements a basic VPN tunnel system using Java, featuring secure communication between client and server through encryption and user authentication. The application is designed with a modular architecture to support future enhancements.

## Features

- **Client-Server Architecture**: Multi-threaded server supporting multiple concurrent connections
- **Encryption**: AES-128 encryption for secure data transmission
- **Authentication**: User authentication system with configurable credentials
- **Configuration Management**: Property-based configuration for both client and server
- **Logging**: Built-in logging system for monitoring and debugging
- **Cross-Platform**: Pure Java implementation works on Windows, Linux, and macOS

## Project Structure

```
src/
├── client/
│   ├── ClientMain.java         # Main client application
│   ├── AuthManager.java        # Client-side authentication
│   └── EncryptionUtils.java    # Client encryption utilities
├── server/
│   ├── ServerMain.java         # Main server application
│   ├── AuthManager.java        # Server-side authentication
│   ├── ClientSession.java      # Client session management
│   └── EncryptionUtils.java    # Server encryption utilities
└── common/
    └── MessageProtocol.java    # Shared communication protocol
```

## Prerequisites

- Java JDK 8 or higher
- Network connectivity between client and server

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/Akarsher/secure_VPN_project.git
   cd secure_VPN_project
   ```

2. **Create bin directory**
   ```bash
   mkdir bin
   ```

3. **Compile the project**
   ```bash
   javac -d bin src/server/*.java src/client/*.java src/common/*.java
   ```

## Usage

### Starting the Server

1. Open a terminal and navigate to the project directory
2. Run the server:
   ```bash
   java -cp bin server.ServerMain
   ```
3. Server will start listening on port 9999

### Connecting with Client

1. Open another terminal window
2. Run the client:
   ```bash
   java -cp bin client.ClientMain
   ```
3. Client will connect to localhost:9999

### Authentication

Default credentials:
- **Username**: admin
- **Password**: password123

## Configuration

### Server Configuration (server_config.properties)
```properties
server.port=9999
server.logFile=server.log
server.allowedUsers=admin,user1,user2
```

### Client Configuration (client_config.properties)
```properties
server.host=localhost
server.port=9999
encryption.key=mySecretKey123
```

## Security Notes

⚠️ **Important**: This is a development version and should not be used in production environments. Current security limitations include:

- Hardcoded credentials
- Basic encryption implementation
- Limited error handling
- No certificate validation

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request


## Contact

- **Author**: Akarsher
- **GitHub**: [@Akarsher](https://github.com/Akarsher)
- **Project Link**: [https://github.com/Akarsher/secure_VPN_project](https://github.com/Akarsher/secure_VPN_project)

---

**Note**: This project is for educational purposes and demonstrates VPN concepts. For production use, consider established VPN solutions with proven security implementations.
