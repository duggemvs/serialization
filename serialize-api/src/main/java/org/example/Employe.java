package org.example;

import java.io.Serializable;

public class Employe implements Serializable {
    int id;

    public Employe(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    String name;
    transient double salary;
}
