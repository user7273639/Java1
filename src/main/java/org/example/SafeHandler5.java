package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.OutputStream;

public class SafeHandler5 implements HttpHandler {
    @Override
    public void handle (HttpExchange exchange){
        try {
            String query = exchange.getRequestURI().getQuery();
            if ("crash=true".equals(query)){
                throw new RuntimeException("crash");
            }
            String response = "OK (no crash)";
            exchange.sendResponseHeaders(200,response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }catch (Exception e ){
            try {
                String error = "Server Error";
                exchange.sendResponseHeaders(500,error.length());

                OutputStream os = exchange.getResponseBody();
                os.write(error.getBytes());
                os.close();
            }catch (Exception ignored){}
            }finally {
            exchange.close();
        }
        }
    }
