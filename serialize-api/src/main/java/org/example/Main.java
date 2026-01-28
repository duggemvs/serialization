package org.example;


import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        Employe employe = new Employe(2, "shiva", 1234);
        Student student = new Student(12);

        // serialization
        try {
            FileOutputStream fileOutputStream = new FileOutputStream("C://Users//shiva//IdeaProjects//serialization//serialize-api//src//main//resources//serializedfile");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(employe);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // de serialization
        try {
            FileInputStream fileInputStream = new FileInputStream("C://Users//shiva//IdeaProjects//serialization//serialize-api//src//main//resources//serializedfile");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            Employe e = (Employe) objectInputStream.readObject();
            System.out.println(e.name);
            System.out.println(e.salary);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        // Externalization - serialization

        try {
            FileOutputStream fileOutputStream1 = new FileOutputStream("C://Users//shiva//IdeaProjects//serialization//serialize-api//src//main//resources//ExternalizationFile");
            ObjectOutputStream objectOutputStream1 = new ObjectOutputStream(fileOutputStream1);
            objectOutputStream1.writeObject(student);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Externalization - de serialization
        try {
            FileInputStream fileInputStream = new FileInputStream("C://Users//shiva//IdeaProjects//serialization//serialize-api//src//main//resources//ExternalizationFile");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
             Student s = (Student) objectInputStream.readObject();
            System.out.println(s.id);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}