package com.simpleserver;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

/*
Creating Simple Web Server in Java
- Create a Java HttpServer with a port number
- Create a HttpHandler for the root path, to get the Header Parameters,
  to get Query Parameters and to get parameters from the Body
- Write the response to Output Stream
*/
public class SimpleHttpServer {
    public static final int DEFAULT_PORT = 9000;
    public static int port;
    private HttpServer httpServer;

    public void start(int port) throws IOException {
        SimpleHttpServer.port = port;
        httpServer = HttpServer.create(new InetSocketAddress(port), 0);
        httpServer.createContext("/", new Handlers.RootHandler());
        httpServer.createContext("/echoHeader", new Handlers.EchoHeaderHandler());
        httpServer.createContext("/echoGet", new Handlers.EchoGetHandler());
        httpServer.createContext("/echoPost", new Handlers.EchoPostHandler());
        httpServer.start();
        System.out.println("Server started at " + port);
    }

    public static void main(String[] args) throws IOException {
        new SimpleHttpServer().start(DEFAULT_PORT);
    }
}
