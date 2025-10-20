package me.code.streams;

import java.util.ArrayList;

public class User {

    private final String name;
    private final String email;
    private final boolean active;

    public User(String name, String email, boolean active) {
        this.name = name;
        this.email = email;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public static ArrayList<User> createUsers() {
        ArrayList<User> users = new ArrayList<>();

        users.add(new User("Alice Johnson", "alice.johnson@email.com", true));
        users.add(new User("Bob Smith", "bob.smith@email.com", true));
        users.add(new User("Carol Williams", "carol.williams@email.com", false));
        users.add(new User("David Brown", "david.brown@email.com", true));
        users.add(new User("Emma Davis", "emma.davis@email.com", true));
        users.add(new User("Frank Miller", "frank.miller@email.com", false));
        users.add(new User("Grace Wilson", "grace.wilson@email.com", true));
        users.add(new User("Henry Moore", "henry.moore@email.com", true));
        users.add(new User("Ivy Taylor", "ivy.taylor@email.com", false));
        users.add(new User("Jack Anderson", "jack.anderson@email.com", true));
        users.add(new User("Karen Thomas", "karen.thomas@email.com", true));
        users.add(new User("Leo Jackson", "leo.jackson@email.com", false));
        users.add(new User("Maria White", "maria.white@email.com", true));
        users.add(new User("Nathan Harris", "nathan.harris@email.com", true));
        users.add(new User("Olivia Martin", "olivia.martin@email.com", false));
        users.add(new User("Paul Thompson", "paul.thompson@email.com", true));
        users.add(new User("Quinn Garcia", "quinn.garcia@email.com", true));
        users.add(new User("Rachel Martinez", "rachel.martinez@email.com", true));
        users.add(new User("Samuel Robinson", "samuel.robinson@email.com", false));
        users.add(new User("Tina Clark", "tina.clark@email.com", true));

        return users;
    }
}
