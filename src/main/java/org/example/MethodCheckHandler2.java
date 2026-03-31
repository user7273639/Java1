package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.OutputStream;

public class MethodCheckHandler2 implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange){
        if (exchange.getRequestMethod().equalsIgnoreCase("GET")) {

            String response = "GET request prcessed";

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write();
            os.close();

        }else {
            exchange.sendResponseHeaders(405, -1);
        }

    }catch(Exception e){
        e.printStackTrace();
    }
}
