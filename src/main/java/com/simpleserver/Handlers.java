package com.simpleserver;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class Handlers {

    public static class RootHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            send(exchange, "<h1>Server start success</h1><h1>Port: " + SimpleHttpServer.port + "</h1>");
        }
    }

    public static class EchoHeaderHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder response = new StringBuilder();
            exchange.getRequestHeaders().forEach((key, value) ->
                    response.append(key).append(" = ").append(value).append("\n"));
            send(exchange, response.toString());
        }
    }

    public static class EchoGetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // GET data is in the URL, after the ?
            send(exchange, format(parseQuery(exchange.getRequestURI().getRawQuery())));
        }
    }

    public static class EchoPostHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // POST data is in the request body
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            send(exchange, format(parseQuery(body)));
        }
    }

    // "name=Asha&age=22" -> {name=Asha, age=22}
    private static Map<String, String> parseQuery(String query) {
        Map<String, String> parameters = new LinkedHashMap<>();
        if (query == null || query.isEmpty()) return parameters;
        for (String pair : query.split("&")) {
            String[] param = pair.split("=", 2);
            String key = URLDecoder.decode(param[0], StandardCharsets.UTF_8);
            String value = param.length > 1 ? URLDecoder.decode(param[1], StandardCharsets.UTF_8) : "";
            parameters.put(key, value);
        }
        return parameters;
    }

    private static String format(Map<String, String> parameters) {
        StringBuilder response = new StringBuilder();
        parameters.forEach((key, value) -> response.append(key).append(" = ").append(value).append("\n"));
        return response.toString();
    }

    private static void send(HttpExchange exchange, String response) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
