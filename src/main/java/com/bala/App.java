package com.bala;

public class App {

    public String greeting(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, DevOps learner!";
        }
        return "Hello, " + name.trim() + "! Welcome to the CodeAlpha Java Gradle project.";
    }

    public int add(int first, int second) {
        return first + second;
    }

    public static void main(String[] args) {
        App app = new App();
        String name = args.length > 0 ? args[0] : "Bala";
        System.out.println(app.greeting(name));
        System.out.println("Build automation check: 20 + 22 = " + app.add(20, 22));
    }
}
