package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.OutputStream;

public class PostBodyHandler4 implements HttpHandler {
    public void handle (HttpExchange exchange){
        try {
            String body = new String(exchange.getRequestBody().readAllBytes());
            String response = "body:\n" + body;
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }catch (Exception e ){
            e.printStackTrace();
        }
    }
}
