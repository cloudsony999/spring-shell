package com.example.demo;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

@ShellComponent
public class HelloCommand {
    @ShellMethod(key = "amitava", value = "Say hello")
    public String hello() {
        return "Hello, world from Amitava!!!";
    }

    @ShellMethod(key = "tom", value = "Say goodbye")
    public String goodbye() {
        return "Goodbye friends!!!";
    }

    @ShellMethod(key = "tomojit", value = "Say hello to Tomojit")
    public String hello(@ShellOption(value = "name", defaultValue = "world") String name) {
        return "Hello how are You, " + name + "!";
    }
}
