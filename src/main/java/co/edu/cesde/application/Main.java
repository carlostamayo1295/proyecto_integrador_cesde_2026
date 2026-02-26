package co.edu.cesde.application;

import co.edu.cesde.model.Person;

public class Main {

    public Main() {
    }

    public static void main(String[] args) {

        Person person = new Person();

        person.setUserId(1L);
        person.setCode("123456");
        person.setDocumentNumber("123456789");
        person.setFirstName("Jhon");
        person.setLastName("Doe");
        person.setStatus("ACTIVE");

        System.out.println("User ID: " + person.getUserId());
        System.out.println("Code: " + person.getCode());
        System.out.println("Document Number:" + person.getDocumentNumber());
        System.out.println("First Name: " + person.getFirstName());
        System.out.println("Last Name: " + person.getLastName());
        System.out.println("Status: " + person.getStatus());

        Person person2 = new Person();

        person2.setUserId(5L);

        System.out.println(person2.getUserId());

    }
}
