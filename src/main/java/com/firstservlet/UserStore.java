package com.firstservlet;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Keeps users in memory, so they are cleared when Tomcat restarts
public class UserStore {

    // Thread-safe map, because Tomcat handles each request on its own thread
    private static final Map<String, String> USERS = new ConcurrentHashMap<>();

    // Returns false if the name is already taken
    public static boolean register(String name, String password) {
        return USERS.putIfAbsent(name, password) == null;
    }

    public static boolean isValid(String name, String password) {
        return password.equals(USERS.get(name));
    }
}
