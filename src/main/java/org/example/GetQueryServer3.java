package org.example;

import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;

public class GetQueryServer3 {
    public static void main (String[] args)throws Exception{

        HttpServer server = HttpServer.create(new InetSocketAddress(8080),0);
        server.createContext("/hello", new GetQueryHandler3());
        server.start();
        System.out.println("Server started ");
    }
}
