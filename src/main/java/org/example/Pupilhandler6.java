package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class Pupilhandler6 implements HttpHandler {
    public void handle (HttpExchange exchange){
        try {
            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")){
                exchange.sendResponseHeaders(405,-1);
                return;
            }
            List<Pupil6>list = new ArrayList<>();
            list.add(new Pupil6("Giorgi",16,90));
            list.add(new Pupil6("Nika",17,85));

            objectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(list);
            byte[]bytes = json.getBytes();

            exchange.getRequestHeaders().add("Type","app/json");
            exchange.sendResponseHeaders(200, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
